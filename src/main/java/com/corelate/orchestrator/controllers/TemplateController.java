package com.corelate.orchestrator.controllers;

import com.corelate.orchestrator.constants.AppConstants;
import com.corelate.orchestrator.constants.AppConstants;
import com.corelate.orchestrator.dto.*;
import com.corelate.orchestrator.entity.Template;
import com.corelate.orchestrator.service.IAppService;
import com.corelate.orchestrator.service.ITemplateService;
import com.corelate.orchestrator.service.client.AppFeignClient;
import io.github.resilience4j.retry.annotation.Retry;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Seth Hernandez
 */

@Tag(
        name = "CRUD REST APIs for Orchestrator in Corelate",
        description = "CRUD REST APIs in Corelate to CREATE, UPDATE, FETCH AND DELETE orchestrator details"
)

@RestController
@RequestMapping(path="/template", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
public class TemplateController {

    private static final Logger logger = LoggerFactory.getLogger(TemplateController.class);

    private final ITemplateService iTemplateService;

    public TemplateController(ITemplateService iTemplateService) {
        this.iTemplateService = iTemplateService;
    }

    @Operation(
            summary = "Create Template REST API",
            description = "REST API to create new Template inside Corelate"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP Status CREATED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @PostMapping("/create")
    public ResponseEntity<TemplateDto> createTemplate(@Valid @RequestBody TemplateDto templateDto) {
        logger.debug("createTemplate method start");
        TemplateDto newTemplateDto = iTemplateService.createTemplate(templateDto);
        logger.debug("createTemplate method end");
        return ResponseEntity.status(HttpStatus.OK).body(newTemplateDto);
    }

    @Operation(
            summary = "Fetch Template Details REST API",
            description = "REST API to fetch Template details based on a template ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/fetch")
    public ResponseEntity<TemplateDto> fetchTemplateDetails(@RequestParam
                                                           Long templateId) {
        logger.debug("fetchTemplateDetails method start ");
        TemplateDto templateDto = iTemplateService.fetchTemplate(templateId);
        logger.debug("fetchTemplateDetails method end");
        return ResponseEntity.status(HttpStatus.OK).body(templateDto);
    }
    @Operation(
            summary = "Fetch Templates Details REST API",
            description = "REST API to fetch all Customers"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/fetch/all")
    public ResponseEntity<List<TemplateDto>> fetchAllTemplates() {
        logger.debug("fetchAllTemplates method start");
        List<TemplateDto> templateDtos = iTemplateService.fetchAllTemplate();
        logger.debug("fetchAllTemplates method end");
        return ResponseEntity.status(HttpStatus.OK).body(templateDtos);
    }

    @Operation(
            summary = "Update Template Details REST API",
            description = "REST API to update tempalte"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Expectation Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @PutMapping(value = "/update")
    public ResponseEntity<ResponseDto> updateTemplateDetails(@Valid @RequestBody TemplateDto templateDto) {
        logger.debug("updateTemplateDetails method start");
        boolean isUpdated = iTemplateService.updateTemplate(templateDto);
        logger.debug("updateTemplateDetails method end");
        if(isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AppConstants.STATUS_200, AppConstants.MESSAGE_200));
        }else{
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AppConstants.STATUS_417, AppConstants.MESSAGE_417_UPDATE));
        }
    }

    @Operation(
            summary = "Update Template Details REST API",
            description = "REST API to update tempalte"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Expectation Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @PutMapping(value = "/update/xml", consumes = "application/xml", produces = "application/json")
    public ResponseEntity<ResponseDto> updateTemplateDetailsXml(@Valid @RequestBody TemplateDtoXml templateDtoXml) {
        logger.debug("updateTemplateDetailsXml method start");
        boolean isUpdated = iTemplateService.updateTemplateXml(templateDtoXml);
        logger.debug("updateTemplateDetailsXml method end");
        if(isUpdated) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AppConstants.STATUS_200, AppConstants.MESSAGE_200));
        }else{
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AppConstants.STATUS_417, AppConstants.MESSAGE_417_UPDATE));
        }
    }

    @Operation(
            summary = "Delete Account & Customer Details REST API",
            description = "REST API to delete Customer &  Account details based on a mobile number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Expectation Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteTemplate(@RequestParam
                                                            Long templateId) {
        logger.debug("deleteTemplate method start");
        boolean isDeleted = iTemplateService.deleteTemplate(templateId);
        logger.debug("deleteTemplate method end");
        if(isDeleted) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AppConstants.STATUS_200, AppConstants.MESSAGE_200));
        }else{
            return ResponseEntity
                    .status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AppConstants.STATUS_417, AppConstants.MESSAGE_417_DELETE));
        }
    }


    @Operation(
            summary = "Fetch Process Details REST API",
            description = "REST API to fetch Template details based on a process ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @GetMapping("/process/fetch")
    public ResponseEntity<ProcessDto> fetchProcessDetails(@RequestParam
                                                            String processId) {
        logger.debug("fetchProcessDetails method start ");
        ProcessDto processDto = iTemplateService.fetchProcessById(processId);
        logger.debug("fetchProcessDetails method end");
        return ResponseEntity.status(HttpStatus.OK).body(processDto);
    }

    @GetMapping("/process/fetch/step")
    public ResponseEntity<FlowPageDto> fetchPageProcessDetails(@RequestParam
                                                          Long templateId, String fromProcess, Integer step) {
        logger.debug("fetchPageProcessDetails method start ");
        FlowPageDto flowPageDto = iTemplateService.fetchProcessByToProcess(templateId, fromProcess, step);
        logger.debug("fetchPageProcessDetails method end");
        return ResponseEntity.status(HttpStatus.OK).body(flowPageDto);
    }


    @Operation(
            summary = "Update Application Details REST API",
            description = "REST API to update application"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "Expectation Failed"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    }
    )
    @PutMapping(value = "/update/application")
    public ResponseEntity<ApplicationDto> updateTemplateApplication(@Valid @RequestBody ApplicationDto applicationDto) {
        logger.debug("updateTemplateApplication method start");
//        boolean isUpdated = iTemplateService.updateTemplateApplication(applicationDto);
        ApplicationDto returnApplicationDto = iTemplateService.updateTemplateApplication(applicationDto);
        logger.debug("updateTemplateApplication method end");
        return ResponseEntity.status(HttpStatus.OK).body(returnApplicationDto);

//        if(isUpdated) {
//            return ResponseEntity
//                    .status(HttpStatus.OK)
//                    .body(new ResponseDto(AppConstants.STATUS_200, AppConstants.MESSAGE_200));
//        }else{
//            return ResponseEntity
//                    .status(HttpStatus.EXPECTATION_FAILED)
//                    .body(new ResponseDto(AppConstants.STATUS_417, AppConstants.MESSAGE_417_UPDATE));
//        }
    }
}
