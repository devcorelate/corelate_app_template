package com.corelate.orchestrator.service;

import java.util.List;

public interface IContentService {

    /**
     * @param contentDto
     */
    void createContent(ContentDto contentDto);

    /**
     * @param templateId
     */
    List<ContentDto> fetchAllContentByTemplateId(Long templateId);

}
