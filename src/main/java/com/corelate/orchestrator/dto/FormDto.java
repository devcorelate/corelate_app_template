package com.corelate.orchestrator.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class FormDto {

    @NotEmpty(message = "Template name can not be empty")
    private String formName;

    private Long processId;

    private String formDescription;

    private List<FormFieldDto> fields;
}
// SAMPLE DTO