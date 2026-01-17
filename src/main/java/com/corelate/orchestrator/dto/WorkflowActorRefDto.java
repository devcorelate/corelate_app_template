package com.corelate.orchestrator.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class WorkflowActorRefDto {
	// "role" or "user"
	private String type;
	// role name or user ID
	private String value;
}
