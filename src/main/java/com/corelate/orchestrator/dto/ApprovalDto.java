package com.corelate.orchestrator.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class ApprovalDto extends BaseDto{
	private Long approvalId;
	private String approvalType;
	private String gatewayId;
	private String approveBy;
	private Long sortOrder;
	private boolean isApprove;
}
