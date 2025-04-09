package com.corelate.orchestrator.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class TemplateDto {

    private Long templateId;

    @NotEmpty(message = "Template name can not be empty")
    private String templateName;

    @NotNull(message = "Template type not selected")
    private String templateType;

    private String fileName;

    private String templateDescription;

    private Long version;

    private List<ProcessDto> processes;

    private List<FlowDto> flows;

    private LocalDateTime purchaseAt;

    private LocalDateTime createdAt;

    private String createdBy;

    private boolean isPublish;

    private List<ApplicationConfigDto> applicationConfigDtos;

}
// SAMPLE DTO