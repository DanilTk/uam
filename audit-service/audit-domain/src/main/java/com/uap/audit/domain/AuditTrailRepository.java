package com.uap.audit.domain;

import static com.uap.audit.domain.command.AuditTrailCommand.CreateAuditTrailCommand;

public interface AuditTrailRepository {

	void save(CreateAuditTrailCommand command);
}
