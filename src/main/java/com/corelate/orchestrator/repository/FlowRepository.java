package com.corelate.orchestrator.repository;

import com.corelate.orchestrator.entity.Flow;
import com.corelate.orchestrator.entity.Process;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface FlowRepository extends JpaRepository<Flow, String> {

    Optional<Flow> findByFlowId(String flowId);

    List<Flow> findAllFlowByFromProcess(String fromProcess);

    List<Flow> findAllFlowByToProcess(String toProcess);

    List<Flow> findAllFlowByTemplateId(Long templateId);

    @Transactional
    @Modifying
    void deleteByFlowId(String flowId);

}
