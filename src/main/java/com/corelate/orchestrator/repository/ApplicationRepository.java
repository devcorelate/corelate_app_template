package com.corelate.orchestrator.repository;

import com.corelate.orchestrator.entity.Application;
import com.corelate.orchestrator.entity.Process;
import com.corelate.orchestrator.entity.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, String> {

    Optional<Application> findApplicationByTaskId(String taskId);


    List<Application> findAllApplicationByTemplateId(Long tempateId);

    @Transactional
    @Modifying
    void deleteApplicationByTemplateId(Long templateId);
}
