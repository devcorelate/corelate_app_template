package com.corelate.orchestrator.service.impl;

import com.corelate.orchestrator.dto.ProcessDto;
import com.corelate.orchestrator.dto.TemplateMsgDto;
import com.corelate.orchestrator.entity.Process;
import com.corelate.orchestrator.exeption.ResourceNotFoundException;
import com.corelate.orchestrator.exeption.TemplateAlreadyExistsException;
import com.corelate.orchestrator.mapper.ProcessMapper;
import com.corelate.orchestrator.repository.ProcessRepository;
import com.corelate.orchestrator.utility.JwtUtil;
import com.corelate.orchestrator.dto.TemplateDto;
import com.corelate.orchestrator.entity.Template;
import com.corelate.orchestrator.mapper.TemplateMapper;
import com.corelate.orchestrator.repository.TemplateRepository;
import com.corelate.orchestrator.service.ITemplateService;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
@AllArgsConstructor
public class TemplateServiceImpl implements ITemplateService {

    private static final Logger log = LoggerFactory.getLogger(TemplateServiceImpl.class);

    private TemplateRepository templateRepository;
    private ProcessRepository processRepository;
    private final StreamBridge streamBridge;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public void createTemplate(TemplateDto templateDto) {
        Template template = TemplateMapper.mapToTemplate(templateDto, new Template());
        long randomTempNumber = 1000000000L + new Random().nextInt(900000000);
        if(templateRepository.findByTemplateId(randomTempNumber).isEmpty()) {
            randomTempNumber = 1000000000L + new Random().nextInt(900000000);
        }

        template.setTemplateId(randomTempNumber);
        template.setFileName("No File Attached");
        template.setCreatedBy("Admin");
        template.setVersion(Long.valueOf(1));
        template.setCreatedAt(LocalDateTime.now());
        template.setPublish(false);
        templateRepository.save(template);


    }

    @Override
    public TemplateDto fetchTemplate(Long templateId) {

        Template template = templateRepository.findByTemplateId(templateId).orElseThrow(
                () -> new ResourceNotFoundException("Template", "Template ID", String.valueOf(templateId))
        );

        return TemplateMapper.mapToTemplatesDto(template, new TemplateDto());
    }

    @Override
    public List<TemplateDto> fetchAllTemplate() {

        List<TemplateDto> templateDtos = new ArrayList<>();
        List<Template> templates = templateRepository.findAll();
        for (Template template : templates) {

            TemplateDto templateDto = TemplateMapper.mapToTemplatesDto(template, new TemplateDto());
            templateDtos.add(templateDto);
        }
        return templateDtos;
    }

    @Override
    public boolean updateTemplate(TemplateDto templateDto) {
        boolean isUpdated = false;
        if(templateDto !=  null) {
            Template template = templateRepository.findByTemplateId(templateDto.getTemplateId()).orElseThrow(
                    () -> new ResourceNotFoundException("Template", "Template ID", templateDto.getTemplateId().toString())
            );
            TemplateMapper.mapToTemplate(templateDto, template);
            template = templateRepository.save(template);

            Long templateId = template.getTemplateId();
            for (ProcessDto processDto : templateDto.getProcessDtos()) {
                Process process = ProcessMapper.mapToProcess(processDto, new Process());
                processRepository.save(process);

            }

        }
        return isUpdated;
    }

    @Override
    public boolean deleteTemplate(Long templateId) {
        Template template = templateRepository.findByTemplateId(templateId).orElseThrow(
                ()-> new ResourceNotFoundException("Template", "Template ID", String.valueOf(templateId))
        );

        List<Process> processes = processRepository.findAllProcessByTemplateId(templateId);

        for(Process process: processes){
            processRepository.deleteByProcessId(process.getProcessId());
        }

        templateRepository.deleteByTemplateId(templateId);

        return true;
    }

    @Override
    public void updateCommunicationStatus(Long templateId) {
    }

    private void sendCommunication(Template template) {
        var templateMsgDto = new TemplateMsgDto(template.getTemplateId(), template.getTemplateName());
        log.info("Sending Communication request for the details: {}", templateMsgDto);
        var result = streamBridge.send("sendCommunication-out-0", templateMsgDto);
        log.info("Is the Communication request successfully triggered ? : {}", result);
    }

}
