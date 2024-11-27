package com.corelate.orchestrator.dto;

import jakarta.persistence.Id;
import lombok.Data;

@Data
public class FlowDto {

    private String flowId;

    private String fromProcess;

    private String toProcess;

}
