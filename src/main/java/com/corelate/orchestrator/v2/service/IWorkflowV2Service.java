package com.corelate.orchestrator.v2.service;

import com.corelate.orchestrator.v2.dto.WorkflowBuilderDto;

public interface IWorkflowV2Service {

    WorkflowBuilderDto create(WorkflowBuilderDto dto);

    WorkflowBuilderDto get(String workflowId);

    WorkflowBuilderDto update(String workflowId, WorkflowBuilderDto dto);

    void delete(String workflowId);
}