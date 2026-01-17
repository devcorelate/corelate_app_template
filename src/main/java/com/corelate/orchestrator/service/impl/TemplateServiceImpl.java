package com.corelate.orchestrator.service.impl;

import com.corelate.orchestrator.dto.*;
import com.corelate.orchestrator.entity.*;
import com.corelate.orchestrator.entity.Process;
import com.corelate.orchestrator.exeption.ResourceNotFoundException;
import com.corelate.orchestrator.repository.*;
import com.corelate.orchestrator.service.client.AppFeignClient;
import com.corelate.orchestrator.utility.JwtUtil;
import com.corelate.orchestrator.mapper.TemplateMapper;
import com.corelate.orchestrator.service.ITemplateService;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import java.io.StringReader;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class TemplateServiceImpl implements ITemplateService {

    private static final Logger log = LoggerFactory.getLogger(TemplateServiceImpl.class);
    private TemplateRepository templateRepository;
    private final StreamBridge streamBridge;

    @Autowired
    private JwtUtil jwtUtil;
    private ProcessRepository processRepository;
    private PageRepository pageRepository;
    private FlowRepository flowRepository;
    private ApplicationRepository applicationRepository;
    private ApprovalRepository approvalRepository;
    private AppFeignClient appFeignClient;

    @Override
    public TemplateDto createTemplate(TemplateDto templateDto) {
        Template template = TemplateMapper.mapToTemplate(templateDto, new Template());
        long randomTempNumber = 1000000000L + new Random().nextInt(900000000);
        if(templateRepository.findByTemplateId(randomTempNumber).isEmpty()) {
            randomTempNumber = 1000000000L + new Random().nextInt(900000000);
        }
        templateDto. setTemplateId(randomTempNumber);
        template.setTemplateId(randomTempNumber);
        template.setFileName(templateDto.getFileName());
        template.setCreatedBy(templateDto.getCreatedBy());
        template.setCreatedByEmail(templateDto.getCreatedByEmail());
        template.setVersion(Long.valueOf(1));
        template.setCreatedAt(LocalDateTime.now());
        template.setPublish(false);
        templateRepository.save(template);
        return templateDto;

    }

    @Override
    @Transactional(readOnly = true)
    public TemplateDto fetchTemplate(Long templateId) {

        Template template = templateRepository.findByTemplateId(templateId).orElseThrow(
                () -> new ResourceNotFoundException("Template", "Template ID", String.valueOf(templateId))
        );

        List<Process> processes = processRepository.findAllProcessByTemplateId(template.getTemplateId());
        List<ProcessDto> processDtos = new ArrayList<>();

        TemplateDto templateDto = TemplateMapper.mapToTemplatesDto(template, new TemplateDto());

        for (Process process : processes) {
            ProcessDto processDto = TemplateMapper.mapToProcessDto(process, new ProcessDto());

            switch (processDto.getProcessType()) {
                case "START":

                    break;
                case "GATEWAY":
                    System.out.println("Process type is GATEWAY. Handling decision-making...");
                    // Add logic for GATEWAY
                    break;

                case "FORM":
//                        Form forms = formRepository.findByProcessId(processDto.getProcessId()).orElseThrow(
//                                () -> new ResourceNotFoundException("Process", "Process ID", processDto.getProcessId())
//                        );
//                        processDto.setAdditionalConfig(forms);
                    break;

                case "PAGE":
                    Page page = pageRepository.findByProcessId(processDto.getProcessId()).orElseThrow(
                            () -> new ResourceNotFoundException("Process", "Process ID", processDto.getProcessId())
                    );
                    processDto.setAdditionalConfig(page);
                    break;


                case "APPROVAL":
                    System.out.println("Process type is APPROVAL. Processing approval...");
                    // Add logic for APPROVAL
                    break;

                case "END":
                    System.out.println("Process type is END. Finalizing process...");
                    // Add logic for END
                    break;

                default:

                    // Handle unknown process type
                    break;
            }

            processDtos.add(processDto);

        }

        List<Flow> flows = flowRepository.findAllFlowByTemplateId(template.getTemplateId());
        List<FlowDto> flowDtos = new ArrayList<>();
        for (Flow flow : flows) {
            FlowDto flowDto = new FlowDto();
            flowDto.setFlowId(flow.getFlowId());
            flowDto.setFromProcess(flow.getFromProcess());
            flowDto.setToProcess(flow.getToProcess());
            flowDtos.add(flowDto);
        }
        templateDto.setProcesses(processDtos);
        templateDto.setFlows(flowDtos);
        templateDto.setXmlData(template.getXmlData());
        List<ApplicationConfigDto> applicationConfigDtos = new ArrayList<>();
        List<Application> applications = applicationRepository.findAllApplicationByTemplateId(template.getTemplateId());
        for (Application application : applications) {
            List<Approval> approvals = approvalRepository.findByGatewayId(application.getTaskId());
            List<ApprovalDto> approvalDtos = approvals.stream().map(this::mapToDto)
                    .collect(Collectors.toList());
            ApplicationConfigDto applicationConfigDto = new ApplicationConfigDto();
            applicationConfigDto.setFormId(application.getTaskId());
            applicationConfigDto.setTitle(application.getTitle());
            applicationConfigDto.setMessage(application.getMessage());
            applicationConfigDto.setDescription(application.getDescription());
            applicationConfigDto.setSelectedForm(application.getSelectedForm());
            applicationConfigDto.setTaskType(application.getTaskType());
            applicationConfigDto.setApprovalType(application.getApprovalType());
            applicationConfigDto.setSuccessRedirect(application.getSuccessRedirect());
            applicationConfigDto.setFailRedirect(application.getFailRedirect());
            applicationConfigDto.setUsers(application.getUsers());
            applicationConfigDto.setActions(application.getActions());
            applicationConfigDtos.add(applicationConfigDto);
        }
        templateDto.setApplicationConfigDtos(applicationConfigDtos);
        return templateDto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TemplateDto> fetchAllTemplate() {

        List<TemplateDto> templateDtos = new ArrayList<>();
        List<Template> templates = templateRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
        List<PublishDto> publishList = new ArrayList<>();
        try {
            publishList = appFeignClient.getAllPublished();
            log.info("Publish list retrieved: size={}, content={}",
            publishList != null ? publishList.size() : 0, publishList);
        } catch (Exception ex) {
            // log error
            log.error("Feign Client Fetch Publish Error", ex);
        }

        for (Template template : templates) {
            List<Process> processes = processRepository.findAllProcessByTemplateId(template.getTemplateId());
            List<ProcessDto> processDtos = new ArrayList<>();
            TemplateDto templateDto = TemplateMapper.mapToTemplatesDto(template, new TemplateDto());

            // PUBLISH UPDATE


            if (publishList != null && !publishList.isEmpty()) {
//                    boolean isPublished = publishList.stream()
//                            .anyMatch(p -> p.getApplicationId().equals(String.valueOf(template.getTemplateId())) && p.isPublish());
                boolean isPublished = Optional.ofNullable(publishList)
                        .orElse(Collections.emptyList())
                        .stream()
                        .filter(p -> p.getApplicationId().equals(String.valueOf(template.getTemplateId())))
                        .map(PublishDto::isPublish)
                        .findFirst()
                        .orElse(false);
                templateDto.setPublish(isPublished);
            } else {
                templateDto.setPublish(false);
            }
                // do your logic


            for (Process process : processes) {
                ProcessDto processDto = TemplateMapper.mapToProcessDto(process, new ProcessDto());

                switch (processDto.getProcessType()) {
                    case "START":

                        break;
                    case "GATEWAY":
                        System.out.println("Process type is GATEWAY. Handling decision-making...");
                        // Add logic for GATEWAY
                        break;

                    case "FORM":
//                        Form forms = formRepository.findByProcessId(processDto.getProcessId()).orElseThrow(
//                                () -> new ResourceNotFoundException("Process", "Process ID", processDto.getProcessId())
//                        );
//                        processDto.setAdditionalConfig(forms);
                        break;

                    case "PAGE":
                        Page page = pageRepository.findByProcessId(processDto.getProcessId()).orElseThrow(
                                () -> new ResourceNotFoundException("Process", "Process ID", processDto.getProcessId())
                        );
                        processDto.setAdditionalConfig(page);
                        break;


                    case "APPROVAL":
                        System.out.println("Process type is APPROVAL. Processing approval...");
                        // Add logic for APPROVAL
                        break;

                    case "END":
                        System.out.println("Process type is END. Finalizing process...");
                        // Add logic for END
                        break;

                    default:

                        // Handle unknown process type
                        break;
                }

                processDtos.add(processDto);

            }

            List<Flow> flows = flowRepository.findAllFlowByTemplateId(template.getTemplateId());
            List<FlowDto> flowDtos = new ArrayList<>();
            for (Flow flow : flows) {
                FlowDto flowDto = new FlowDto();
                flowDto.setFlowId(flow.getFlowId());
                flowDto.setFromProcess(flow.getFromProcess());
                flowDto.setToProcess(flow.getToProcess());
                flowDtos.add(flowDto);
            }
            templateDto.setProcesses(processDtos);
            templateDto.setFlows(flowDtos);
            templateDtos.add(templateDto);
        }
        return templateDtos;
    }

    @Override
    public ProcessDto fetchProcessById(String processId) {
        Process process = processRepository.findByProcessId(processId).orElseThrow(
                () -> new ResourceNotFoundException("Template", "Template ID", processId)
        );

        ProcessDto  processDto  = TemplateMapper.mapToProcessDto(process, new ProcessDto());

        return processDto;
    }

    @Override
    public FlowPageDto fetchProcessByToProcess(Long templateId, String fromProcess, Integer step) {

        Template template = templateRepository.findByTemplateId(templateId).orElseThrow(
                () -> new ResourceNotFoundException("Template", "Template ID", templateId.toString())
        );

        List<Flow> flows = flowRepository.findAllFlowByTemplateId(templateId);
        if(step == null){
            step = 0;
        }


        String toProcess = null;
        String flowId = null;

        int flowlength = flows.size();

        if(step >= flowlength){
            step = flowlength - 1;
        }

        ProcessDto processDto = new ProcessDto();

        for (Flow flow : flows) {
                if(step.equals(flow.getStep())) {
                    flowId = flow.getFlowId();
                    toProcess = flow.getToProcess();
                    if(fromProcess == null) {
                        fromProcess = flow.getFromProcess();
                    }


                    Process process = processRepository.findByProcessId(fromProcess).orElseThrow(
                            () -> new ResourceNotFoundException("Process", "Process ID", flow.getFromProcess())
                    );

                    processDto = TemplateMapper.mapToProcessDto(process, new ProcessDto());
                    switch (processDto.getProcessType()) {
                        case "START":

                            break;
                        case "GATEWAY":
                            System.out.println("Process type is GATEWAY. Handling decision-making...");
                            // Add logic for GATEWAY
                            break;

                        case "FORM":

                            break;

                        case "PAGE":
                            Page page = pageRepository.findByProcessId(processDto.getProcessId()).orElseThrow(
                                    () -> new ResourceNotFoundException("Process", "Process ID", flow.getFromProcess())
                            );
                            processDto.setAdditionalConfig(page);
                            break;


                        case "APPROVAL":
                            System.out.println("Process type is APPROVAL. Processing approval...");
                            // Add logic for APPROVAL
                            break;

                        case "END":
                            System.out.println("Process type is END. Finalizing process...");
                            // Add logic for END
                            break;

                        default:

                            // Handle unknown process type
                            break;
                    }

                    break; // Exit the loop once the condition is met
                }
        }

//        for(Flow flow : template.get)

        FlowPageDto flowPageDto = new FlowPageDto();
        flowPageDto.setProcessDto(processDto);
        flowPageDto.setTemplateId(templateId);
        flowPageDto.setToProcess(toProcess);
        flowPageDto.setFlowId(flowId);
        flowPageDto.setStep(step);
        return flowPageDto;
    }

    @Override
    public boolean updateTemplateXml(TemplateDtoXml templateDtoXml) {
        boolean isUpdated = false;
        if(templateDtoXml !=  null) {
            Template template = templateRepository.findByTemplateId(templateDtoXml.getTemplateId()).orElseThrow(
                    () -> new ResourceNotFoundException("Template", "Template ID", templateDtoXml.getTemplateId().toString())
            );
            TemplateMapper.mapToTemplateXml(templateDtoXml, template);
            template.setUpdatedAt(LocalDateTime.now());
            template.setUpdatedBy(template.getCreatedBy());

            try {
                     BpmnDefinitionDto parsedXml = parseBpmnXml(removeXmlDeclaration(templateDtoXml.getTemplateXml()));
                     Process process =  new Process(
                             parsedXml.getProcess().getId(),
                             templateDtoXml.getTemplateId(),
                             "START",
                             parsedXml.getProcess().getName(),
                             "none"
                             );
                     processRepository.save(process);

                    List<BpmnDefinitionDto.Task> tasks = parsedXml.getProcess().getTasks();
                    for(BpmnDefinitionDto.Task task :  tasks) {
                        Process taskrocess =  new Process(
                                task.getId(),
                                templateDtoXml.getTemplateId(),
                                "PAGE",
                                task.getName(),
                                "none"
                        );
                        processRepository.save(taskrocess);
                    }

            } catch (JAXBException | SAXException e) {
                throw new RuntimeException(e);
            }
            template = templateRepository.save(template);

            isUpdated = true;

//            Long templateId = template.getTemplateId();
//            for (ProcessDto processDto : templateDto.getProcessDtos()) {
//                Process process = ProcessMapper.mapToProcess(processDto, new Process());
//                processRepository.save(process);
//
//            }

        }
        return isUpdated;
    }

    public String removeXmlDeclaration(String xml) {
        return xml.replaceAll("^\\?xml.*?\\?>", "").trim();
    }

    public BpmnDefinitionDto parseBpmnXml(String xml) throws JAXBException, SAXException {
        JAXBContext context = JAXBContext.newInstance(BpmnDefinitionDto.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        // Custom InputSource to handle the XML with declaration
        InputSource inputSource = new InputSource(new StringReader(xml));
        return (BpmnDefinitionDto) unmarshaller.unmarshal(inputSource);
    }

    @Override
    public boolean updateTemplate(TemplateDto templateDto) {
        boolean isUpdated = false;
        if(templateDto !=  null) {
            Template template = templateRepository.findByTemplateId(templateDto.getTemplateId()).orElseThrow(
                    () -> new ResourceNotFoundException("Template", "Template ID", templateDto.getTemplateId().toString())
            );

            TemplateMapper.mapToTemplate(templateDto, template);
            templateRepository.save(template);

            for(ProcessDto processDto: templateDto.getProcesses()) {
                Process process = processRepository.findByProcessId(processDto.getProcessId()).orElse(
                        new Process()
                );
                Object additionalConfig = processDto.getAdditionalConfig();

                TemplateMapper.mapToProcess(processDto, process);
                switch (processDto.getProcessType()) {
                    case "START":

                        break;
                    case "GATEWAY":
                        System.out.println("Process type is GATEWAY. Handling decision-making...");
                        // Add logic for GATEWAY
                        break;

                    case "FORM":
//                        FormDto formDto = (FormDto) additionalConfig;
//                        Form forms = new Form();
//                        TemplateMapper.mapToForm(formDto, forms);
//                        formRepository.save(forms);
                        break;

                    case "PAGE":
                        PageDto pageDto = (PageDto) additionalConfig;
                        Page page = new Page();
                        TemplateMapper.mapToPage(pageDto, page);
                        pageRepository.save(page);
                        break;


                    case "APPROVAL":
                        System.out.println("Process type is APPROVAL. Processing approval...");
                        // Add logic for APPROVAL
                        break;

                    case "END":
                        System.out.println("Process type is END. Finalizing process...");
                        // Add logic for END
                        break;

                    default:

                        // Handle unknown process type
                        break;
                }

                processRepository.save(process);
            }
            int step = 0;
            for(FlowDto flowDto : templateDto.getFlows()) {
                Flow flow = flowRepository.findByFlowId(flowDto.getFlowId()).orElse(
                        new Flow()
                );
                flow.setFlowId(flowDto.getFlowId());
                flow.setToProcess(flowDto.getToProcess());
                flow.setFromProcess(flowDto.getFromProcess());
                flow.setTemplateId(templateDto.getTemplateId());
                flow.setStep(step++);
                flowRepository.save(flow);
            }

            isUpdated = true;

//            Long templateId = template.getTemplateId();
//            for (ProcessDto processDto : templateDto.getProcessDtos()) {
//                Process process = ProcessMapper.mapToProcess(processDto, new Process());
//                processRepository.save(process);
//
//            }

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
    @Transactional
    public ApplicationDto updateTemplateApplication(ApplicationDto applicationDto) {

        // Update template
        Template template = templateRepository.findByTemplateId(applicationDto.getTemplateId())
                .orElseThrow(() -> new ResourceNotFoundException("Template", "Template ID", applicationDto.getTemplateId().toString()));

        template.setTemplateDescription(retainIfNotBlank(applicationDto.getTemplateDescription(), template.getTemplateDescription()));
        template.setTemplateName(retainIfNotBlank(applicationDto.getTemplateName(), template.getTemplateName()));
        template.setXmlData(applicationDto.getXmlData());
        template.setUpdatedBy(applicationDto.getUpdateUser());
        template.setUpdatedAt(LocalDateTime.now());

        templateRepository.save(template);

        // Update or insert Applications
        for (ApplicationConfigDto applicationConfigDto : applicationDto.getApplicationConfigDtos()) {
            Application application = applicationRepository.findApplicationByTaskId(applicationConfigDto.getFormId())
                    .orElseGet(() -> {
                        Application newApplication = new Application();
                        newApplication.setTaskId(applicationConfigDto.getFormId()); // use formId as taskId
                        return newApplication; // just return object → save later
                    });

            // ✅ Always update fields (whether new or existing)
            application.setTemplateId(applicationDto.getTemplateId());
            application.setTaskType(applicationConfigDto.getTaskType());
            application.setTitle(applicationConfigDto.getTitle());
            application.setDescription(applicationConfigDto.getDescription());
            application.setMessage(applicationConfigDto.getMessage());
            application.setApprovalType(applicationConfigDto.getApprovalType());
            application.setSuccessRedirect(applicationConfigDto.getSuccessRedirect());
            application.setFailRedirect(applicationConfigDto.getFailRedirect());
            application.setSelectedForm(applicationConfigDto.getSelectedForm());

            // Defensive copy to avoid modifying input list
            List<String> users = applicationConfigDto.getUsers() != null ? new ArrayList<>(applicationConfigDto.getUsers()) : new ArrayList<>();
            application.setUsers(users);

            List<String> actions = applicationConfigDto.getActions() != null ? new ArrayList<>(applicationConfigDto.getActions()) : new ArrayList<>();
            application.setActions(actions);

            applicationRepository.save(application);
        }

        return deleteRemovedApplicationsByXml(applicationDto);
    }

    @Transactional
    public ApplicationDto deleteRemovedApplicationsByXml(ApplicationDto applicationDto) {
        String xmlData = applicationDto.getXmlData();
        Long templateId = applicationDto.getTemplateId();

        ApplicationDto filteredApplicationDto = new ApplicationDto();
        List<ApplicationConfigDto> filteredApplicationConfigDtos = new ArrayList<>();

        // Fetch all existing applications by templateId
        List<Application> existingApplications = applicationRepository.findAllApplicationByTemplateId(templateId);

        for (Application app : existingApplications) {
            String taskId = app.getTaskId();

            // ✅ Check if taskId is found in XML string
            boolean isPresentInXml = xmlData.contains("id=\"" + taskId + "\"");

            if (!isPresentInXml) {
                applicationRepository.delete(app);
                System.out.println("Deleted Application with taskId: " + taskId + " (not found in XML)");
            } else {
                // ✅ Map Application → ApplicationConfigDto
                ApplicationConfigDto configDto = new ApplicationConfigDto();
                configDto.setFormId(app.getTaskId());
                configDto.setTitle(app.getTitle());
                configDto.setMessage(app.getMessage());
                configDto.setDescription(app.getDescription());
                configDto.setSelectedForm(app.getSelectedForm());
                configDto.setTaskType(app.getTaskType());
                configDto.setApprovalType(app.getApprovalType());
                configDto.setSuccessRedirect(app.getSuccessRedirect());
                configDto.setFailRedirect(app.getFailRedirect());
                configDto.setUsers(app.getUsers());
                configDto.setActions(app.getActions());

                filteredApplicationConfigDtos.add(configDto);

                System.out.println("Retained Application with taskId: " + taskId + " (found in XML)");
            }
        }

        filteredApplicationDto.setApplicationConfigDtos(filteredApplicationConfigDtos);
        filteredApplicationDto.setTemplateId(applicationDto.getTemplateId());
        filteredApplicationDto.setXmlData(applicationDto.getXmlData());
        filteredApplicationDto.setUpdateUser(applicationDto.getUpdateUser());

        return filteredApplicationDto;
    }


    @Override
    public void updateCommunicationStatus(Long templateId) {

    }

    private String retainIfNotBlank(String newValue, String oldValue) {
        return (newValue != null && !newValue.trim().isEmpty()) ? newValue : oldValue;
    }

    private void sendCommunication(Template template) {
        var templateMsgDto = new TemplateMsgDto(template.getTemplateId(), template.getTemplateName());
        log.info("Sending Communication request for the details: {}", templateMsgDto);
        var result = streamBridge.send("sendCommunication-out-0", templateMsgDto);
        log.info("Is the Communication request successfully triggered ? : {}", result);
    }

    private ApprovalDto mapToDto(Approval entity) {
        ApprovalDto dto = new ApprovalDto();
        dto.setApprovalId(entity.getApprovalId());
        dto.setApprovalType(entity.getApprovalType());
        dto.setGatewayId(entity.getGatewayId());
        dto.setApproveBy(entity.getApproveBy());
        dto.setSortOrder(entity.getSortOrder());
        dto.setApprove(entity.isApprove());
        dto.setCreatedBy(entity.getCreatedBy());
        dto.setCreatedByEmail(entity.getCreatedByEmail());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setUpdatedBy(entity.getUpdatedBy());
        return dto;
    }

    public List<PublishDto> getPublishedForms() {
        return appFeignClient.getAllPublished();
    }

}
