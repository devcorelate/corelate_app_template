package com.corelate.orchestrator.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkflowNodeStatusDto {

	private String nodeId;
	private String appId;
	private String label;

	// Local/app-specific status for this node
	private String localStatus;

	// Who can act on this node (roles/users)
	private List<WorkflowActorRefDto> actors;

	// Small data produced by this node (IDs/refs)
	private Map<String, Object> data;

	private LocalDateTime startedAt;
	private LocalDateTime completedAt;
}
