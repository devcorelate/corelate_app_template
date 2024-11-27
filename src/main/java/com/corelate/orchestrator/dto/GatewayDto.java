package com.corelate.orchestrator.dto;

import jakarta.persistence.Id;
import lombok.Data;

@Data
public class GatewayDto {

    private String name;

    private Long processId;

    private FlowDto flowDto;

    private boolean withApproval;

    private String description;

}
