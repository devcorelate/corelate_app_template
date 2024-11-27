package com.corelate.orchestrator.service;
import com.corelate.orchestrator.dto.FlowPageDto;
import com.corelate.orchestrator.dto.ProcessDto;
import com.corelate.orchestrator.dto.TemplateDto;
import com.corelate.orchestrator.dto.TemplateDtoXml;

import java.util.List;

public interface ITemplateService {

    /**
     * @param templateDto - TemplateDto Object
     * @return Template Details
     */
    void createTemplate(TemplateDto templateDto);

    /**
     *     @param templateId - Input Template ID
     *     @return Customer Details
     */
    TemplateDto fetchTemplate(Long templateId);

    /**
     *
     *     @return List of TemplateDTOs Details
     */
    List<TemplateDto> fetchAllTemplate();

    /**
     *     @param templateDtoXml - TemplateDto Object
     *     @return boolean indicating if the update of Template detail is successful or not
     */
    boolean updateTemplateXml(TemplateDtoXml templateDtoXml);


    /**
     *     @param templateDto - TemplateDto Object
     *     @return boolean indicating if the update of Template detail is successful or not
     */
    boolean updateTemplate(TemplateDto templateDto);

    /**
     *     @param templateId - templateId Object
     *     @return boolean indicating if the update of Account detail is successful or not
     */
    boolean deleteTemplate(Long templateId);

    /**
     * @param templateId - Long
     */
    void updateCommunicationStatus(Long templateId);


    ProcessDto fetchProcessById(String processId);


    FlowPageDto fetchProcessByToProcess(Long templateId, String fromProcess, Integer step);
}
