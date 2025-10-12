package com.uap.dlq.messaging.domain.repository;

import com.uap.dlq.messaging.domain.model.DlqEventMetadata;
import com.uap.dlq.messaging.domain.model.RetryStatus;

import java.util.List;
import java.util.Set;

public interface DlqRepository {

	void save(DlqEventMetadata metadata);

	void invalidate(String id);

	void markAsRetrying(String id);

	List<DlqEventMetadata> findAllByRetryStatusExcluding(Set<RetryStatus> collection);
}
