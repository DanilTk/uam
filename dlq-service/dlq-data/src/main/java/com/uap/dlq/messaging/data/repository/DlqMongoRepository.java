package com.uap.dlq.messaging.data.repository;

import com.uap.dlq.messaging.data.document.DlqEventDocument;
import com.uap.dlq.messaging.domain.model.DlqEventMetadata;
import com.uap.dlq.messaging.domain.model.RetryReason;
import com.uap.dlq.messaging.domain.model.RetryStatus;
import com.uap.shared.exception.ObjectNotFoundException;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Set;

public interface DlqMongoRepository extends MongoRepository<DlqEventDocument, String> {

	default DlqEventDocument getById(String id) {
		return findById(id).orElseThrow(() -> ObjectNotFoundException.byUid(id, DlqEventMetadata.class));
	}

	List<DlqEventDocument> findAllByRetryStatusNotIn(Set<RetryStatus> collection);

	List<DlqEventDocument> findAllByRetryStatusAndRetryReasonIsNull(RetryStatus retryStatus);

	List<DlqEventDocument> findAllByRetryStatusAndRetryReason(RetryStatus retryStatus, RetryReason retryReason);
}
