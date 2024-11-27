package com.corelate.orchestrator.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class ProcessDto {

    @NotEmpty(message = "Template not Selected")
    private Long templateId;

    @NotEmpty(message = "Process cannot be null")
    private String processId;

    @NotEmpty(message = "Process Type not Selected")
    private String processType; //"START", "GATEWAY", "FORM", "PAGE", or "APPROVAL", "END"

    @NotEmpty(message = "Please enter Process Name")
    private String processName;

    private String processDescription;

    @JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", include = JsonTypeInfo.As.EXISTING_PROPERTY)
    @JsonSubTypes({
            @JsonSubTypes.Type(value = FormDto.class, name = "FORM"),
            @JsonSubTypes.Type(value = PageDto.class, name = "PAGE"),
            @JsonSubTypes.Type(value = ApprovalDto.class, name = "APPROVAL")
    })
    private Object additionalConfig;

}
// SAMPLE DTO