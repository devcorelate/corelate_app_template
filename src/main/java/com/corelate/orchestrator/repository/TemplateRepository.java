package com.corelate.orchestrator.repository;

import com.corelate.orchestrator.dto.TemplateDto;
import com.corelate.orchestrator.entity.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface TemplateRepository extends JpaRepository<Template,Long> {

    Optional<Template> findByTemplateId(Long tempateId);

    @Transactional
    @Modifying
    void deleteByTemplateId(Long templateId);
}
