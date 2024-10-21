package com.corelate.orchestrator.controllers;

import com.corelate.orchestrator.constants.AppConstants;
import com.corelate.orchestrator.dto.ErrorResponseDto;
import com.corelate.orchestrator.dto.FormDto;
import com.corelate.orchestrator.dto.ResponseDto;
import com.corelate.orchestrator.dto.TemplateDto;
import com.corelate.orchestrator.service.IFormService;
import com.corelate.orchestrator.service.ITemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Seth Hernandez
 */

@Tag(
        name = "CRUD REST APIs for Orchestrator in Corelate",
        description = "CRUD REST APIs in Corelate to CREATE, UPDATE, FETCH AND DELETE orchestrator details"
)

@RestController
@RequestMapping(path="/form", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
public class FormController {

    private static final Logger logger = LoggerFactory.getLogger(FormController.class);

    private final IFormService iFormService;

    public FormController(IFormService iFormService) {
        this.iFormService = iFormService;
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
    public ResponseEntity<ResponseDto> createForm(@Valid @RequestBody FormDto formDto) {
        logger.debug("createForm method start");
        iFormService.createForm(formDto);
        logger.debug("createForm method end");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(AppConstants.STATUS_201, AppConstants.MESSAGE_201));
    }
}
