package com.corelate.orchestrator.dto;

import lombok.Data;

@Data
public class ApprovalStatusUpdateRequestDto {
	private String gatewayId;
	private String sessionId;
	private String approveBy;
	private boolean approve;
}