package com.uap.beta.data.repository.jpa;

import com.uap.beta.data.entity.OrderEntity;
import com.uap.beta.domain.Order;
import com.uap.shared.exception.ObjectNotFoundException;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.repository.ListCrudRepository;

import java.util.UUID;

@JaversSpringDataAuditable
public interface OrderJpaRepository extends ListCrudRepository<OrderEntity, UUID> {

	default OrderEntity getByUuid(UUID uuid) {
		return findById(uuid).orElseThrow(() -> ObjectNotFoundException.byUuid(uuid, Order.class));
	}

}
