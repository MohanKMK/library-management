package com.mohan.sbmongo.dto;

import lombok.Data;

@Data
public class SearchRequest {
	private String keyword;
	private String sortBy = "createdAt";
	private String sortDirection = "desc";
	private Integer page = 0;
	private Integer size = 10;
	private String filter;

	@Data
	public static class PaginationInfo {
		private int page;
		private int size;
		private long totalElements;
		private int totalPages;
		private boolean first;
		private boolean last;

		public PaginationInfo(int page, int size, long totalElements) {
			this.page = page;
			this.size = size;
			this.totalElements = totalElements;
			this.totalPages = (int) Math.ceil((double) totalElements / size);
			this.first = page == 0;
			this.last = page >= totalPages - 1;
		}
	}
}