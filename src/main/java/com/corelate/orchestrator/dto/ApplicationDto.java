package com.corelate.orchestrator.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class ApplicationDto {

	private Long templateId;

	private String templateName;

	private String templateDescription;

	private Long version;

	private List<ApplicationConfigDto> applicationConfigDtos;

}
// SAMPLE DTO
