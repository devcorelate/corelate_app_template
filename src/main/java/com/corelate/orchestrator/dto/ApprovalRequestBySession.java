package com.corelate.orchestrator.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class ApprovalRequestBySession extends BaseDto{
	private String gatewayId;
	private String sessionId;
}
