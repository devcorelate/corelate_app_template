package com.corelate.orchestrator.dto;

import jakarta.persistence.Id;
import lombok.Data;

@Data
public class FormValueDto {

    private Long fieldId;

    private String value;

    private String status;
}
// SAMPLE DTO