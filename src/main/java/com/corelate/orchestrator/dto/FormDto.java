package com.corelate.orchestrator.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class FormDto {

    private String formName;

    private String processId;

    private String formDescription;

    private List<FormFieldDto> fields;
}
// SAMPLE DTO