package com.uap.alpha.messaging.factory;

import com.uap.avro.domain.ExampleItem;
import com.uap.avro.domain.ExampleMetadataEvent;
import com.uap.shared.util.TimeProvider;
import com.uap.shared.util.UuidProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Component
@RequiredArgsConstructor
public class ExampleEventFactory {
	private final UuidProvider uuidProvider;
	private final TimeProvider timeProvider;

	public ExampleMetadataEvent create(String text) {
		return ExampleMetadataEvent.newBuilder()
			.setEventId(uuidProvider.getUuid().toString())
			.setSource(text)
			.setTimestamp(timeProvider.getInstant())
			.setItems(generateExampleItems())
			.build();
	}

	private List<ExampleItem> generateExampleItems() {
		ThreadLocalRandom random = ThreadLocalRandom.current();

		int size = random.nextInt(5, 21);
		List<ExampleItem> items = new ArrayList<>(size);

		for (int i = 0; i < size; i++) {
			String id = uuidProvider.getUuid().toString();
			String name = "Item-" + (i + 1);
			int count = random.nextInt(1, 101);
			double value = Math.round(random.nextDouble(1.0, 1000.0) * 100.0) / 100.0;

			items.add(new ExampleItem(id, name, count, value));
		}

		return items;
	}

}

