package com.corelate.orchestrator.v2.controller;

import com.corelate.orchestrator.v2.dto.WorkflowBuilderDto;
import com.corelate.orchestrator.v2.service.IWorkflowV2Service;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2/workflow")
@RequiredArgsConstructor
public class WorkflowControllerV2 {

    private final IWorkflowV2Service service;

    @PostMapping
    public WorkflowBuilderDto create(@RequestBody WorkflowBuilderDto dto) {
        return service.create(dto);
    }

    @GetMapping("/{workflowId}")
    public WorkflowBuilderDto get(@PathVariable String workflowId) {
        return service.get(workflowId);
    }

    @PutMapping("/{workflowId}")
    public WorkflowBuilderDto update(
            @PathVariable String workflowId,
            @RequestBody WorkflowBuilderDto dto) {
        return service.update(workflowId, dto);
    }

    @DeleteMapping("/{workflowId}")
    public void delete(@PathVariable String workflowId) {
        service.delete(workflowId);
    }
}