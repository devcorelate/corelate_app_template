package com.corelate.orchestrator.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class TemplateDto {

    @NotEmpty(message = "Template name can not be empty)
    private String name;

    @NotEmpty(message = "Template type not selected")
    private Long typeId;

    private String fileName;

    private String description;

    private Long version;

    private LocalDateTime purchaseAt;


}
// SAMPLE DTO