package com.uap.beta.data.repository;

import com.uap.beta.data.entity.OrderEntity;
import com.uap.beta.data.mapper.OrderMapper;
import com.uap.beta.data.repository.jpa.OrderJpaRepository;
import com.uap.beta.domain.Order;
import com.uap.beta.domain.OrderRepository;
import com.uap.shared.util.TimeProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import static com.uap.beta.domain.command.OrderCommand.CreateOrderCommand;
import static com.uap.beta.domain.command.OrderCommand.UpdateOrderCommand;
import static org.springframework.transaction.annotation.Isolation.READ_UNCOMMITTED;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryDb implements OrderRepository {
	private final OrderMapper mapper;
	private final OrderJpaRepository orderJpaRepository;
	private final TimeProvider timeProvider;

	@Override
	@Transactional(isolation = READ_UNCOMMITTED)
	public Order save(CreateOrderCommand command) {
		OrderEntity entity = mapper.map(command);
		OrderEntity savedEntity = orderJpaRepository.save(entity);
		return mapper.map(savedEntity);
	}

	@Override
	@Transactional(isolation = READ_UNCOMMITTED)
	public Order update(UpdateOrderCommand command) {
		OrderEntity existingEntity = orderJpaRepository.getByUuid(command.uuid());

		existingEntity.setName(command.name());
		existingEntity.setPrice(command.price());
		existingEntity.setStatus(command.status());
		existingEntity.setUpdatedAt(timeProvider.getInstant());

		OrderEntity updatedEntity = orderJpaRepository.save(existingEntity);
		return mapper.map(updatedEntity);
	}
}
