package com.corelate.orchestrator.controllers;

import com.corelate.orchestrator.constants.AppConstants;
import com.corelate.orchestrator.dto.ErrorResponseDto;
import com.corelate.orchestrator.dto.ResponseDto;
import com.corelate.orchestrator.dto.WorkflowTemplateDto;
import com.corelate.orchestrator.service.IWorkflowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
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
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Seth Hernandez
 */

@Tag(
		name = "CRUD REST APIs for Orchestrator Workflows in Corelate",
		description = "APIs to CREATE, VALIDATE, PUBLISH, FETCH and LIST workflow templates"
)
@RestController
@RequestMapping(path = "/workflow", produces = MediaType.APPLICATION_JSON_VALUE)
@Validated
public class WorkflowController {

	private static final Logger logger = LoggerFactory.getLogger(WorkflowController.class);

	private final IWorkflowService workflowService;

	public WorkflowController(IWorkflowService workflowService) {
		this.workflowService = workflowService;
	}

	@Operation(summary = "Create Workflow Template",
			description = "Create a new workflow template (draft) using the builder JSON")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "HTTP Status CREATED"),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@PostMapping("/create")
	public ResponseEntity<ResponseDto> createWorkflow(@Valid @RequestBody WorkflowTemplateDto templateDto) {
		logger.debug("createWorkflow start");
		workflowService.createTemplate(templateDto);
		logger.debug("createWorkflow end");
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ResponseDto(AppConstants.STATUS_201, AppConstants.MESSAGE_201));
	}

	@Operation(summary = "Validate Workflow Template",
			description = "Run server-side validation for nodes, edges, status mappings, roles, and SLAs")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Validation OK",
					content = @Content(schema = @Schema(implementation = ResponseDto.class))),
			@ApiResponse(responseCode = "400", description = "Validation Failed",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@PostMapping("/validate")
	public ResponseEntity<?> validateWorkflow(@Valid @RequestBody WorkflowTemplateDto templateDto) {
		logger.debug("validateWorkflow start");
		workflowService.validateTemplate(templateDto);
		logger.debug("validateWorkflow end");
		return ResponseEntity.ok(new ResponseDto(AppConstants.STATUS_200, AppConstants.MESSAGE_200));
	}

	@Operation(summary = "Publish Workflow Template",
			description = "Publish a validated workflow template version so new cases can use it")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK"),
			@ApiResponse(responseCode = "404", description = "Workflow or version not found",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@PostMapping("/publish/{workflowId}/v/{version}")
	public ResponseEntity<ResponseDto> publishWorkflow(
			@Parameter(description = "Workflow ID (e.g., DAQ1822)") @PathVariable String workflowId,
			@Parameter(description = "Version number") @PathVariable Integer version) {
		logger.debug("publishWorkflow start: {} v{}", workflowId, version);
		workflowService.publishTemplate(workflowId, version);
		logger.debug("publishWorkflow end");
		return ResponseEntity.ok(new ResponseDto(AppConstants.STATUS_200, AppConstants.MESSAGE_200));
	}

	@Operation(summary = "Get Workflow Template by ID and Version",
			description = "Fetch a specific workflow template definition for design-time or runtime use")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK",
					content = @Content(schema = @Schema(implementation = WorkflowTemplateDto.class))),
			@ApiResponse(responseCode = "404", description = "Workflow or version not found",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@GetMapping("/{workflowId}/v/{version}")
	public ResponseEntity<WorkflowTemplateDto> getWorkflow(
			@Parameter(description = "Workflow ID (e.g., DAQ1822)") @PathVariable String workflowId,
			@Parameter(description = "Version number") @PathVariable Integer version) {
		logger.debug("getWorkflow start: {} v{}", workflowId, version);
		WorkflowTemplateDto dto = workflowService.getTemplate(workflowId, version);
		logger.debug("getWorkflow end");
		return ResponseEntity.ok(dto);
	}

	@Operation(summary = "List Workflow Templates",
			description = "List workflow templates with optional published filter")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK",
					content = @Content(array = @ArraySchema(schema = @Schema(implementation = WorkflowTemplateDto.class)))),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@GetMapping("/list")
	public ResponseEntity<List<WorkflowTemplateDto>> listWorkflows(
			@Parameter(description = "Filter by published flag") @RequestParam(required = false) Boolean published,
			@Parameter(description = "Optional search by name or description") @RequestParam(required = false) String q) {
		logger.debug("listWorkflows start: published={}, q={}", published, q);
		List<WorkflowTemplateDto> list = workflowService.listTemplates(published, q);
		logger.debug("listWorkflows end: {} items", (list != null ? list.size() : 0));
		return ResponseEntity.ok(list);
	}
}

