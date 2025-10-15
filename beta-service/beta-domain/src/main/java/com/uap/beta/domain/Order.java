package com.uap.beta.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {

	@NonNull
	private UUID uuid;

	@NonNull
	private String name;

	@NonNull
	private BigDecimal price;

	@NonNull
	private OrderStatus status;

	@NonNull
	private LocalDateTime createdAt;

	@NonNull
	private LocalDateTime updatedAt;
}
