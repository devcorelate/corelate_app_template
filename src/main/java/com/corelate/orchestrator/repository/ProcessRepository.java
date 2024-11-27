package com.corelate.orchestrator.repository;

import com.corelate.orchestrator.entity.Process;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProcessRepository extends JpaRepository<Process, String> {

    Optional<Process> findByProcessId(String processId);

    List<Process> findAllProcessByTemplateId(Long templateId);

    @Transactional
    @Modifying
    void deleteByProcessId(String processId);

}
