package com.uap.beta.domain;

import static com.uap.beta.domain.command.OrderCommand.CreateOrderCommand;
import static com.uap.beta.domain.command.OrderCommand.UpdateOrderCommand;

public interface OrderRepository {

	Order save(CreateOrderCommand command);
	
	Order update(UpdateOrderCommand command);
}
