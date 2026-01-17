package com.corelate.orchestrator.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class ApprovalUpdateDto extends BaseDto{
	private Long appId;
	private boolean isApprove;
}
