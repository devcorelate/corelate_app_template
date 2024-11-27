package com.corelate.orchestrator.dto;

import jakarta.persistence.Id;
import lombok.Data;

@Data
public class FlowPageDto {

    private String flowId;

    private Long templateId;

    private Integer step;

    private String toProcess;

    private ProcessDto processDto;

}
