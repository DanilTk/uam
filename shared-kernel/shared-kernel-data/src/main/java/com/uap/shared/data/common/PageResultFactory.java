package com.uap.shared.data.common;

import com.uap.shared.model.PageResult;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class PageResultFactory {

	public <T> PageResult<T> create(Page<T> page) {
		return PageResult.<T>builder()
			.content(page.getContent())
			.pageSize(page.getSize())
			.pageIndex(page.getNumber())
			.totalPages(page.getTotalPages())
			.totalElements(page.getTotalElements())
			.build();
	}

}
