package com.corelate.orchestrator.v2.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "task_binding_v2")
public class TaskBinding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String elementId;
    private String elementType;
    private String name;
    private String appId;
    private String audience;

    @ManyToOne
    @JoinColumn(name = "workflow_id")
    private WorkflowV2 workflow;
}