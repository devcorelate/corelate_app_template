package com.corelate.orchestrator.v2.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "workflow_v2")
public class WorkflowV2 {

    @Id
    private String workflowId;

    private String name;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String bpmnXml;

    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "workflow", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TaskBinding> taskBindings;
}