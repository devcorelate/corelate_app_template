package com.corelate.orchestrator.mapper;


import com.corelate.orchestrator.dto.*;
import com.corelate.orchestrator.entity.Form;
import com.corelate.orchestrator.entity.Page;
import com.corelate.orchestrator.entity.Process;
import com.corelate.orchestrator.entity.Template;

import java.time.LocalDateTime;

public class TemplateMapper {

    public static TemplateDto mapToTemplatesDto(Template template, TemplateDto templateDto){
        templateDto.setTemplateId(template.getTemplateId());
        templateDto.setTemplateName(template.getTemplateName());
        templateDto.setTemplateDescription(template.getTemplateDescription());
        templateDto.setTemplateType(template.getTemplateType());
        templateDto.setFileName(template.getFileName());
        templateDto.setPurchaseAt(template.getPurchaseAt());
        templateDto.setCreatedAt(template.getCreatedAt());
        templateDto.setUpdatedAt(template.getUpdatedAt());
        templateDto.setCreatedBy(template.getCreatedBy());
        templateDto.setPublish(template.isPublish());
        templateDto.setVersion(template.getVersion());
        return templateDto;
    }

    public static Template mapToTemplate(TemplateDto templateDto, Template template){
        template.setTemplateName(templateDto.getTemplateName());
        template.setTemplateDescription(templateDto.getTemplateDescription());
        template.setTemplateType(templateDto.getTemplateType());
        template.setFileName(templateDto.getFileName());
        template.setPurchaseAt(templateDto.getPurchaseAt());
        template.setPublish(templateDto.isPublish());
        template.setVersion(templateDto.getVersion());
        template.setXmlData(templateDto.getXmlData());
        return template;
    }

    public static Template mapToTemplateXml(TemplateDtoXml templateDtoXml, Template template){
        template.setTemplateName(templateDtoXml.getTemplateName());
        template.setTemplateDescription(templateDtoXml.getTemplateDescription());
        template.setTemplateType(templateDtoXml.getTemplateType());
        template.setFileName(templateDtoXml.getFileName());
        template.setPublish(templateDtoXml.isPublish());
        template.setVersion(templateDtoXml.getVersion());
        return template;
    }

    public static Process mapToProcess(ProcessDto processDto, Process process) {
        process.setTemplateId(processDto.getTemplateId());
        process.setProcessType(processDto.getProcessType());
        process.setProcessId(processDto.getProcessId());
        process.setProcessName(processDto.getProcessName());
        process.setProcessDescription(process.getProcessDescription());
        return process;
    }

    public static ProcessDto mapToProcessDto(Process process, ProcessDto processDto) {
        processDto.setTemplateId(process.getTemplateId());
        processDto.setProcessType(process.getProcessType());
        processDto.setProcessId(process.getProcessId());
        processDto.setProcessName(process.getProcessName());
        processDto.setProcessDescription(process.getProcessDescription());
        return processDto;
    }

    public static Page mapToPage(PageDto pageDto, Page page) {
        page.setProcessId(pageDto.getProcessId());
        page.setPageTitle(pageDto.getPageTitle());
        page.setPageDescription(pageDto.getPageDescription());
        page.setPageId(pageDto.getPageId());
        return page;
    }

    public static Form mapToForm(FormDto formDto, Form form) {
        form.setProcessId(formDto.getProcessId());
        form.setFormDescription(formDto.getFormDescription());
        form.setFormName(formDto.getFormName());
        return form;
    }

}
