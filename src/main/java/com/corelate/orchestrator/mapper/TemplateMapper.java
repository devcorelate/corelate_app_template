package com.corelate.orchestrator.mapper;


import com.corelate.orchestrator.dto.TemplateDto;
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
        return template;
    }

}
