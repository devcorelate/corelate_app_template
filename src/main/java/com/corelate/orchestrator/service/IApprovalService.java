package com.corelate.orchestrator.service;

import com.corelate.orchestrator.dto.ApprovalDto;
import com.corelate.orchestrator.dto.ApprovalRequestBySession;
import com.corelate.orchestrator.dto.ApprovalUpdateDto;
import jakarta.validation.Valid;

import java.util.List;

public interface IApprovalService {

	List<ApprovalDto> addAllApprovals(List<ApprovalDto> dtos);

	List<ApprovalDto> deleteByGatewayId(String gatewayId);

	List<ApprovalDto> getByGatewayId(String gatewayId);

	boolean updateApprovalStatus(String gatewayId, String sessionId, String approveBy, boolean approve);

	List<ApprovalDto> createApprovalRequest(@Valid ApprovalRequestBySession approvalRequestBySession);

	List<ApprovalDto> getApprovalByEmail(String email);

	List<ApprovalDto> updateApprovalById(ApprovalUpdateDto dto);
}
