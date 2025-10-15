package com.uap.beta.data.mapper;

import com.uap.beta.data.entity.OrderEntity;
import com.uap.beta.domain.Order;
import com.uap.shared.util.TimeProvider;
import com.uap.shared.util.UuidProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

import static com.uap.beta.domain.command.OrderCommand.CreateOrderCommand;

@Component
@RequiredArgsConstructor
public class OrderMapper {
	private final TimeProvider timeProvider;
	private final UuidProvider uuidProvider;

	public OrderEntity map(CreateOrderCommand command) {
		LocalDateTime now = timeProvider.getInstant();
		return OrderEntity.builder()
			.uuid(uuidProvider.getUuid())
			.name(command.name())
			.price(command.price())
			.status(command.status())
			.createdAt(now)
			.updatedAt(now)
			.build();
	}

	public Order map(OrderEntity entity) {
		return Order.builder()
			.uuid(entity.getUuid())
			.name(entity.getName())
			.price(entity.getPrice())
			.status(entity.getStatus())
			.createdAt(entity.getCreatedAt())
			.updatedAt(entity.getUpdatedAt())
			.build();
	}
}
