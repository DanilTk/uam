package com.uap.audit.data.repository;

import com.uap.audit.data.entity.AuditTrailEntity;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface AuditTrailRepository extends ListCrudRepository<AuditTrailEntity, UUID> {
}
