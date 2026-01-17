package com.corelate.orchestrator.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkflowEventDto {

	private String nodeId;
	private String appId;

	private String eventKey;
	private String mappedStatus;   // global status after this event

	private String actor;          // user:123 | system | role:internal-verifier
	private LocalDateTime occurredAt;

	private Map<String, Object> details;
}
