package com.uap.audit.data.repository.jpa;

import com.uap.audit.data.entity.AuditTrailEntity;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

public interface AuditTrailJpaRepository extends ListCrudRepository<AuditTrailEntity, UUID> {
}
