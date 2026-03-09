package com.corelate.orchestrator.v2.repository;

import com.corelate.orchestrator.v2.entity.WorkflowV2;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkflowV2Repository extends JpaRepository<WorkflowV2, String> {
}