package com.corelate.orchestrator.mapper;


import com.corelate.orchestrator.dto.FormDto;
import com.corelate.orchestrator.dto.TemplateDto;
import com.corelate.orchestrator.entity.Form;
import com.corelate.orchestrator.entity.Template;

import java.time.LocalDateTime;

public class FormMapper {

    public static FormDto mapToFormDto(Form form, FormDto formDto){
        formDto.setFormName(form.getFormName());
        formDto.setFormDescription(form.getFormDescription());
        return formDto;
    }

    public static Form mapToForm(FormDto formDto, Form form){
        form.setFormName(formDto.getFormName());
        form.setFormDescription(formDto.getFormDescription());
        return form;
    }
}
