package com.uap.shared.model;

import lombok.Builder;
import lombok.NonNull;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@Builder(toBuilder = true)
public record PageResult<T>(
	@NonNull
	List<T> content,

	@NonNull
	Integer pageSize,

	@NonNull
	Integer pageIndex,

	@NonNull
	Integer totalPages,

	@NonNull
	Long totalElements
) {

	public <R> PageResult<R> map(Function<? super T, ? extends R> mapper) {
		return PageResult.<R>builder()
			.content(content().stream().map(mapper).collect(Collectors.toList()))
			.pageSize(pageSize)
			.pageIndex(pageIndex)
			.totalPages(totalPages)
			.totalElements(totalElements)
			.build();
	}

}
