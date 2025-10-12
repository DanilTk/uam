package com.uap.dlq.messaging.data;

import com.uap.dlq.messaging.data.document.DlqEventDocument;
import com.uap.dlq.messaging.data.mapper.DlqDocumentMapper;
import com.uap.dlq.messaging.data.mapper.DlqMetadataMapper;
import com.uap.dlq.messaging.data.repository.DlqMongoRepository;
import com.uap.dlq.messaging.domain.model.DlqEventMetadata;
import com.uap.dlq.messaging.domain.model.RetryStatus;
import com.uap.dlq.messaging.domain.repository.DlqRepository;
import com.uap.shared.util.TimeProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.uap.dlq.messaging.domain.model.RetryStatus.MANUAL_REQUIRED;
import static com.uap.dlq.messaging.domain.model.RetryStatus.RETRYING;

@Repository
@RequiredArgsConstructor
public class DlqRepositoryDocumentDb implements DlqRepository {
	private final TimeProvider timeProvider;
	private final DlqMongoRepository dlqMongoRepository;
	private final DlqMetadataMapper dlqMetadataMapper;
	private final DlqDocumentMapper dlqDocumentMapper;

	@Override
	public void save(DlqEventMetadata metadata) {
		DlqEventDocument document = dlqDocumentMapper.map(metadata);
		dlqMongoRepository.save(document);
	}

	@Override
	public void invalidate(String id) {
		DlqEventDocument document = dlqMongoRepository.getById(id);
		document.setRetryStatus(MANUAL_REQUIRED);
		dlqMongoRepository.save(document);
	}

	@Override
	public void markAsRetrying(String id) {
		DlqEventDocument document = dlqMongoRepository.getById(id);
		document.setRetryStatus(RETRYING);
		document.setCreatedAt(timeProvider.getInstant());
		dlqMongoRepository.save(document);
	}

	@Override
	public List<DlqEventMetadata> findAllByRetryStatusExcluding(Set<RetryStatus> collection) {
		return dlqMongoRepository.findAllByRetryStatusNotIn(collection)
			.stream()
			.map(dlqMetadataMapper::map)
			.collect(Collectors.toList());
	}
}
