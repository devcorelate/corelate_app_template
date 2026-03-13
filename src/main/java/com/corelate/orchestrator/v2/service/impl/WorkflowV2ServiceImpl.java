package com.corelate.orchestrator.v2.service.impl;

import com.corelate.orchestrator.v2.dto.WorkflowBuilderDto;
import com.corelate.orchestrator.v2.dto.TaskBindingDto;
import com.corelate.orchestrator.v2.entity.WorkflowV2;
import com.corelate.orchestrator.v2.entity.TaskBinding;
import com.corelate.orchestrator.v2.repository.WorkflowV2Repository;

import com.corelate.orchestrator.v2.service.IWorkflowV2Service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WorkflowV2ServiceImpl implements IWorkflowV2Service {

    private final WorkflowV2Repository repository;

    @Override
    public WorkflowBuilderDto create(WorkflowBuilderDto dto) {

        WorkflowV2 entity = new WorkflowV2();

        entity.setWorkflowId(dto.getWorkflowId());
        entity.setName(dto.getName());
        entity.setBpmnXml(dto.getBpmnXml());
        entity.setUpdatedAt(LocalDateTime.now());
        entity.setCreatedAt(LocalDateTime.now());
        entity.setTaskBindings(
                dto.getTaskBindings().stream().map(bindingDto -> {
                    TaskBinding binding = new TaskBinding();
                    binding.setElementId(bindingDto.getElementId());
                    binding.setElementType(bindingDto.getElementType());
                    binding.setName(bindingDto.getName());
                    binding.setAppId(bindingDto.getAppId());
                    binding.setAudience(bindingDto.getAudience());
                    binding.setWorkflow(entity);
                    return binding;
                }).collect(Collectors.toList())
        );

        repository.save(entity);

        return dto;
    }

    @Override
    public WorkflowBuilderDto get(String workflowId) {
        WorkflowV2 entity = repository.findById(workflowId).orElseThrow();
        WorkflowBuilderDto dto = new WorkflowBuilderDto();

        dto.setWorkflowId(entity.getWorkflowId());
        dto.setName(entity.getName());
        dto.setBpmnXml(entity.getBpmnXml());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }

    @Override
    public WorkflowBuilderDto update(String workflowId, WorkflowBuilderDto dto) {
        repository.deleteById(workflowId);
        return create(dto);
    }

    @Override
    public void delete(String workflowId) {
        repository.deleteById(workflowId);
    }
}