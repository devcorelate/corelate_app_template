package com.corelate.orchestrator.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class PublishDto {

	private String applicationId;

	@JsonProperty("isPublish")
	private boolean isPublish;

	private LocalDateTime publishAt;

	private List<String> emails; // assuming numeric IDs

	private String visibility;

	private String publishBy;

}
