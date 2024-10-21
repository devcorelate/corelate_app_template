package com.corelate.orchestrator.service.impl;

import com.corelate.orchestrator.dto.FormDto;
import com.corelate.orchestrator.dto.TemplateDto;
import com.corelate.orchestrator.entity.Form;
import com.corelate.orchestrator.entity.Template;
import com.corelate.orchestrator.exeption.ResourceNotFoundException;
import com.corelate.orchestrator.mapper.FormMapper;
import com.corelate.orchestrator.mapper.TemplateMapper;
import com.corelate.orchestrator.repository.FormRepository;
import com.corelate.orchestrator.repository.TemplateRepository;
import com.corelate.orchestrator.service.IFormService;
import com.corelate.orchestrator.service.ITemplateService;
import com.corelate.orchestrator.utility.JwtUtil;
import lombok.AllArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class FormServiceImpl implements IFormService {

    private static final Logger log = LoggerFactory.getLogger(FormServiceImpl.class);

    private FormRepository formRepository;
    private final StreamBridge streamBridge;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public void createForm(FormDto formDto) {
        Form form = FormMapper.mapToForm(formDto, new Form());

        form.setCreatedAt(LocalDateTime.now());
        form.setCreatedBy("Admin");

        formRepository.save(form);
    }

    @Override
    public FormDto fetchForm(Long FormId) {
        Form form = formRepository.findByFormId(FormId).orElseThrow(
                ()-> new ResourceNotFoundException("Form", "Id", FormId.toString())
        );

        FormDto formDto = FormMapper.mapToFormDto(form, new FormDto());

        return formDto;
    }

    @Override
    public List<FormDto> fetchAllForm() {
        return List.of();
    }

    @Override
    public boolean updateForm(FormDto formDto) {
        return false;
    }

    @Override
    public boolean deleteForm(String FormId) {
        return false;
    }
}
