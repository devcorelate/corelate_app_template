package com.corelate.orchestrator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class WorkflowTemplateDto implements Serializable {
	@NotBlank
	private String caseId;
	@NotBlank private String workflowId;
	@NotNull
	private Integer version;

	private String workflowName;
	private String status;
	private String currentNodeId;
	private String currentNodeLabel;
	private String initiatorUserId;
	private Map<String, Object> context;

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	private List<WorkflowNodeStatusDto> nodes;
	private List<WorkflowEventDto> timeline;
}
