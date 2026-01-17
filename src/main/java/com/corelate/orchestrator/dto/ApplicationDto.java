package com.corelate.orchestrator.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApplicationDto {

	private Long templateId;

	private String templateName;

	private String templateDescription;

	private Long version;

	private String xmlData;

	private String updateUser;

	private List<ApplicationConfigDto> applicationConfigDtos;

}
// SAMPLE DTO
