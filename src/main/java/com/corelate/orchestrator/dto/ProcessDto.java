package com.corelate.orchestrator.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class ProcessDto {

    @NotEmpty(message = "Template not Selected")
    private Long templateId;

    @NotEmpty(message = "Process Type not Selected")
    private Long processTypeId;

    @NotEmpty(message = "Please enter Process Name")
    private String processName;

    private String processDescription;

    private FormDto formDto;

    private GatewayDto gatewayDto;

}
// SAMPLE DTO