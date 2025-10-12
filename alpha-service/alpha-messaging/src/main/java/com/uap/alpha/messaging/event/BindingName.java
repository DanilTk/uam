package com.uap.alpha.messaging.event;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum BindingName {
	EXAMPLE_OUT_BINDING("example-out-0");

	private final String bindingName;
}
