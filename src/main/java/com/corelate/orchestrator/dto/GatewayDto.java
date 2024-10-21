package com.corelate.orchestrator.dto;

import jakarta.persistence.Id;
import lombok.Data;

@Data
public class GatewayDto {

    private String name;

    private Long processId;

    private String fromProcess;

    private String toProcess;

    private boolean withApproval;

    private Long approvalType;

    private String description;

}
