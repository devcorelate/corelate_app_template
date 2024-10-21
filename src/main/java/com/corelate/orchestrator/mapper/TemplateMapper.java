package com.corelate.orchestrator.mapper;


import com.corelate.orchestrator.dto.TemplateDto;
import com.corelate.orchestrator.entity.Template;

import java.time.LocalDateTime;

public class TemplateMapper {

    public static TemplateDto mapToTemplatesDto(Template template, TemplateDto templateDto){
        templateDto.setTemplateName(template.getTemplateName());
        templateDto.setTemplateDescription(template.getTemplateDescription());
        templateDto.setTemplateTypeId(template.getTemplateTypeId());
        templateDto.setFileName(template.getFileName());
        templateDto.setPurchaseAt(template.getPurchaseAt());
        templateDto.setPublish(template.isPublish());
        templateDto.setVersion(template.getVersion());
        return templateDto;
    }

    public static Template mapToTemplate(TemplateDto templateDto, Template template){
        template.setTemplateName(templateDto.getTemplateName());
        template.setTemplateDescription(templateDto.getTemplateDescription());
        template.setTemplateTypeId(templateDto.getTemplateTypeId());
        template.setFileName(templateDto.getFileName());
        template.setPurchaseAt(templateDto.getPurchaseAt());
        template.setPublish(templateDto.isPublish());
        template.setVersion(templateDto.getVersion());
        return template;
    }

}
