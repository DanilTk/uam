package com.uap.beta.domain.command;

import com.uap.beta.domain.OrderStatus;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

public interface OrderCommand {

	@Builder(toBuilder = true)
	record CreateOrderCommand(
		String name,
		BigDecimal price,
		OrderStatus status
	) {
	}

	@Builder(toBuilder = true)
	record UpdateOrderCommand(
		UUID uuid,
		String name,
		BigDecimal price,
		OrderStatus status
	) {
	}
}
