package com.corelate.orchestrator.v2.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class WorkflowBuilderDto {

    private String workflowId;
    private String name;
    private String bpmnXml;
    private LocalDateTime updatedAt;

    private List<TaskBindingDto> taskBindings;
}