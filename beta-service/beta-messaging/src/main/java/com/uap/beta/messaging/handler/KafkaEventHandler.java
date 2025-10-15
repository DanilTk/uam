package com.uap.beta.messaging.handler;

import com.github.javafaker.Faker;
import com.uap.avro.common.Processing;
import com.uap.avro.envelope.ExampleEventEnvelope;
import com.uap.beta.domain.Order;
import com.uap.beta.domain.OrderRepository;
import com.uap.beta.domain.command.OrderCommand;
import com.uap.shared.audit.annotation.AuditKafka;
import com.uap.shared.messaging.processor.SagaProcessor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

import static com.uap.beta.domain.OrderStatus.PENDING;
import static com.uap.beta.domain.OrderStatus.PROCESSING;
import static com.uap.shared.model.ProcessingStep.IN_CREATE_EXAMPLE_EVENT;

@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaEventHandler {
	private final SagaProcessor sagaProcessor;
	private final OrderRepository orderRepository;
	private final Faker faker = new Faker();

	@AuditKafka(action = IN_CREATE_EXAMPLE_EVENT)
	public void handle(Message<ExampleEventEnvelope> event) {
		ExampleEventEnvelope payload = event.getPayload();
		Processing processing = payload.getProcessing();
		sagaProcessor.advanceStep(processing.getSagaDefinition());

		Order createdOrder = createOrderFromEvent();
		updateOrder(createdOrder);

		sagaProcessor.advanceStep(processing.getSagaDefinition());
	}

	public Order createOrderFromEvent() {
		String orderName = generateRandomOrderName();
		BigDecimal orderPrice = generateRandomOrderPrice();

		OrderCommand.CreateOrderCommand command = OrderCommand.CreateOrderCommand.builder()
			.name(orderName)
			.price(orderPrice)
			.status(PENDING)
			.build();

		return orderRepository.save(command);
	}

	public Order updateOrder(Order existingOrder) {
		String newOrderName = generateRandomOrderName();
		BigDecimal newOrderPrice = generateRandomOrderPrice();

		OrderCommand.UpdateOrderCommand command = OrderCommand.UpdateOrderCommand.builder()
			.uuid(existingOrder.getUuid())
			.name(newOrderName)
			.price(newOrderPrice)
			.status(PROCESSING)
			.build();

		return orderRepository.update(command);
	}

	private String generateRandomOrderName() {
		return faker.commerce().productName() + " Order #" + faker.number().numberBetween(1000, 9999);
	}

	private BigDecimal generateRandomOrderPrice() {
		double price = faker.number().randomDouble(2, 10, 1000);
		return BigDecimal.valueOf(price);
	}
}
