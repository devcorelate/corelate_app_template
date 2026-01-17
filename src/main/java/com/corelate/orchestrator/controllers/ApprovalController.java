package com.corelate.orchestrator.controllers;

import com.corelate.orchestrator.constants.AppConstants;
import com.corelate.orchestrator.dto.*;
import com.corelate.orchestrator.service.IApprovalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(
		name = "CRUD REST APIs for Approval in Corelate",
		description = "CRUD REST APIs in Corelate to CREATE, FETCH, and DELETE approval details"
)
@RestController
@RequestMapping(path = "/approval", produces = { MediaType.APPLICATION_JSON_VALUE })
public class ApprovalController {

	private static final Logger logger = LoggerFactory.getLogger(ApprovalController.class);

	private final IApprovalService iApprovalService;

	public ApprovalController(IApprovalService iApprovalService) {
		this.iApprovalService = iApprovalService;
	}

	@Operation(summary = "Create Approvals", description = "REST API to create a list of approvals")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "HTTP Status CREATED"),
			@ApiResponse(
					responseCode = "500",
					description = "HTTP Status Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))
			)
	})
	@PostMapping("/create")
	public ResponseEntity<ResponseDto> addApprovals(@Valid @RequestBody List<ApprovalDto> approvalDtoList) {
		logger.debug("addApprovals method start");
		iApprovalService.addAllApprovals(approvalDtoList);
		logger.debug("addApprovals method end");
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(new ResponseDto(AppConstants.STATUS_201, AppConstants.MESSAGE_201));
	}

	@Operation(summary = "Create Approvals", description = "REST API to create a list of approvals")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "HTTP Status CREATED"),
			@ApiResponse(
					responseCode = "500",
					description = "HTTP Status Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))
			)
	})
	@PostMapping("/create-approval-request")
	public ResponseEntity<List<ApprovalDto>> createApprovalRequest(@Valid @RequestBody ApprovalRequestBySession approvalRequestBySession) {
		logger.debug("addApprovals method start");
		List<ApprovalDto> approvals = iApprovalService.createApprovalRequest(approvalRequestBySession);
		logger.debug("addApprovals method end");
		return ResponseEntity.status(HttpStatus.OK).body(approvals);
	}

	@Operation(summary = "Delete Approvals by Gateway ID", description = "REST API to delete approvals by gatewayId")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK"),
			@ApiResponse(
					responseCode = "500",
					description = "HTTP Status Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))
			)
	})
	@DeleteMapping("/delete-by-gateway/{gatewayId}")
	public ResponseEntity<List<ApprovalDto>> deleteByGatewayId(@PathVariable String gatewayId) {
		logger.debug("deleteByGatewayId method start");
		List<ApprovalDto> deleted = iApprovalService.deleteByGatewayId(gatewayId);
		logger.debug("deleteByGatewayId method end");
		return ResponseEntity.ok(deleted);
	}

	@Operation(summary = "Get Approvals by Gateway ID", description = "REST API to fetch approvals by gatewayId")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK"),
			@ApiResponse(
					responseCode = "500",
					description = "HTTP Status Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class))
			)
	})
	@GetMapping("/get-by-gateway/{gatewayId}")
	public ResponseEntity<List<ApprovalDto>> getByGatewayId(@PathVariable String gatewayId) {
		logger.debug("getByGatewayId method start");
		List<ApprovalDto> result = iApprovalService.getByGatewayId(gatewayId);
		logger.debug("getByGatewayId method end");
		return ResponseEntity.ok(result);
	}

	@PatchMapping("/update-status")
	public ResponseEntity<ResponseDto> updateApprovalStatus(@RequestBody ApprovalStatusUpdateRequestDto request) {
		boolean updated = iApprovalService.updateApprovalStatus(
				request.getGatewayId(),
				request.getSessionId(),
				request.getApproveBy(),
				request.isApprove()
		);

		if (!updated) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new ResponseDto("404", "Approval not found."));
		}

		return ResponseEntity.ok(new ResponseDto("200", "Approval updated successfully."));
	}

	@Operation(summary = "Get Approvals by Email", description = "Fetch approval list by email (POST for security)")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Success"),
			@ApiResponse(responseCode = "500", description = "Internal Server Error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@PostMapping("/get-by-email")
	public ResponseEntity<List<ApprovalDto>> getByEmail(@RequestBody Map<String, String> request) {
		String email = request.get("email");

		logger.debug("getByEmail start with email: {}", email);
		List<ApprovalDto> result = iApprovalService.getApprovalByEmail(email);
		logger.debug("getByEmail end");
		return ResponseEntity.ok(result);
	}


	@PutMapping("/update-approval-by-id")
	@Operation(summary = "Update Approval Status by ID", description = "Update the approval status of a specific record by its ID.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Approval status updated successfully"),
			@ApiResponse(responseCode = "404", description = "Approval not found"),
			@ApiResponse(responseCode = "500", description = "Internal server error",
					content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	public ResponseEntity<List<ApprovalDto>> updateApprovalById(@RequestBody ApprovalUpdateDto dto) {
		List<ApprovalDto> result = iApprovalService.updateApprovalById(dto);
		logger.debug("getByEmail end");
		return ResponseEntity.ok(result);
	}
}
