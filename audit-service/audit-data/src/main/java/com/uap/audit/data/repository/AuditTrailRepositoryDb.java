package com.uap.audit.data.repository;

import com.uap.audit.data.entity.AuditTrailEntity;
import com.uap.audit.data.mapper.AuditTrailMapper;
import com.uap.audit.data.repository.jpa.AuditTrailJpaRepository;
import com.uap.audit.domain.AuditTrailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import static com.uap.audit.domain.command.AuditTrailCommand.CreateAuditTrailCommand;
import static org.springframework.transaction.annotation.Isolation.READ_UNCOMMITTED;

@Repository
@RequiredArgsConstructor
public class AuditTrailRepositoryDb implements AuditTrailRepository {
	private final AuditTrailMapper mapper;
	private final AuditTrailJpaRepository auditTrailJpaRepository;

	@Override
	@Transactional(isolation = READ_UNCOMMITTED)
	public void save(CreateAuditTrailCommand command) {
		AuditTrailEntity entity = mapper.map(command);
		auditTrailJpaRepository.save(entity);
	}
}
