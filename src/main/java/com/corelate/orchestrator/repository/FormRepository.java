package com.corelate.orchestrator.repository;

import com.corelate.orchestrator.entity.Form;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Repository
public interface FormRepository extends JpaRepository<Form,Long> {

    /**
     * @param formId
     * @return
     */
    Optional<Form> findByFormId(Long formId);

    /**
     * @param formId
     */
    @Transactional
    @Modifying
    void deleteByFormId(Long formId);
}
