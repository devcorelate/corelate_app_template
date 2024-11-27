package com.corelate.orchestrator.repository;

import com.corelate.orchestrator.entity.Page;
import com.corelate.orchestrator.entity.Process;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface PageRepository extends JpaRepository<Page, String> {

    Optional<Page> findByPageId(String pageId);

    List<Page> findAllPageByProcessId(String processId);

    Optional<Page> findByProcessId(String pageId);
    @Transactional
    @Modifying
    void deleteByPageId(String pageId);

}
