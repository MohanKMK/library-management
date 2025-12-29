package com.mohan.sbmongo.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import lombok.Data;

@Data
public class ErrorResponse {
	private LocalDateTime timestamp;
	private int status;
	private String error;
	private String message;
	private String path;
	private String traceId;
	private Map<String, List<String>> validationErrors;

	public ErrorResponse(int status, String error, String message, String path) {
		this.timestamp = LocalDateTime.now();
		this.status = status;
		this.error = error;
		this.message = message;
		this.path = path;
	}

	public ErrorResponse(int status, String error, String message, String path,
			Map<String, List<String>> validationErrors) {
		this(status, error, message, path);
		this.validationErrors = validationErrors;
	}
}
