package com.corelate.orchestrator.service.impl;

import com.corelate.orchestrator.dto.ApprovalDto;
import com.corelate.orchestrator.dto.ApprovalRequestBySession;
import com.corelate.orchestrator.dto.ApprovalUpdateDto;
import com.corelate.orchestrator.entity.Application;
import com.corelate.orchestrator.entity.Approval;
import com.corelate.orchestrator.repository.ApplicationRepository;
import com.corelate.orchestrator.repository.ApprovalRepository;
import com.corelate.orchestrator.service.IApprovalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ApprovalServiceImpl implements IApprovalService {

	private final ApprovalRepository approvalRepository;
	private final ApplicationRepository applicationRepository;

	@Override
	public List<ApprovalDto> addAllApprovals(List<ApprovalDto> dtos) {
		List<Approval> approvals = dtos.stream()
				.map(this::mapToEntity)
				.collect(Collectors.toList());

		return approvalRepository.saveAll(approvals).stream()
				.map(this::mapToDto)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional
	public List<ApprovalDto> deleteByGatewayId(String gatewayId) {
		List<Approval> toDelete = approvalRepository.findByGatewayId(gatewayId);
		approvalRepository.deleteAll(toDelete);
		return toDelete.stream()
				.map(this::mapToDto)
				.collect(Collectors.toList());
	}

	@Override
	public List<ApprovalDto> getByGatewayId(String gatewayId) {
		return approvalRepository.findByGatewayId(gatewayId).stream()
				.map(this::mapToDto)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional
	public boolean updateApprovalStatus(String gatewayId, String sessionId, String approveBy, boolean approve) {
		List<Approval> approvals = approvalRepository.findByGatewayIdAndApproveBy(gatewayId, approveBy);
		if (approvals.isEmpty()) {
			return false;
		}

		for (Approval approval : approvals) {
			approval.setApprove(approve);
			approval.setUpdatedBy(approveBy);
			approval.setUpdatedAt(LocalDateTime.now());
		}

		approvalRepository.saveAll(approvals);
		return true;
	}

	@Override
	public List<ApprovalDto> createApprovalRequest(ApprovalRequestBySession request) {
		String gatewayId = request.getGatewayId();
		String sessionId = request.getSessionId();

		// Step 1: Check if approvals already exist
		List<Approval> existingApprovals = approvalRepository.findByGatewayIdAndSessionId(gatewayId, sessionId);
		if (!existingApprovals.isEmpty()) {
			return existingApprovals.stream().map(this::mapToDto).toList();
		}

		// Step 2: If not found, create new approvals
		Application application = applicationRepository.findById(gatewayId)
				.orElseThrow(() -> new RuntimeException("Application not found: " + gatewayId));

		List<String> users = application.getUsers();
		List<Approval> newApprovals = new ArrayList<>();
		long sortOrder = 1L;

		for (String user : users) {
			Approval approval = Approval.builder()
					.gatewayId(gatewayId)
					.sessionId(sessionId)
					.approvalType(application.getApprovalType())
					.approveBy(user)
					.sortOrder(sortOrder++)
					.isApprove(false)
					.build();

			approval.setCreatedBy(request.getCreatedBy());
			approval.setCreatedByEmail(request.getCreatedByEmail());
			approval.setCreatedAt(LocalDateTime.now());

			newApprovals.add(approval);
		}

		List<Approval> saved = approvalRepository.saveAll(newApprovals);
		return saved.stream().map(this::mapToDto).toList();
	}

	@Override
	public List<ApprovalDto> getApprovalByEmail(String email) {
		return approvalRepository.findByApproveBy(email).stream()
				.map(this::mapToDto)
				.collect(Collectors.toList());
	}

	@Override
	public List<ApprovalDto> updateApprovalById(ApprovalUpdateDto dto) {
		Optional<Approval> approvalOpt = approvalRepository.findByApprovalId(dto.getAppId());
		String email = "seth@gmail.com";
		if (approvalOpt.isEmpty()) {
			throw new RuntimeException("Approval record not found for ID: " + dto.getAppId());
		}

		Approval approval = approvalOpt.get();
		approval.setApprove(true);
		approval.setUpdatedAt(LocalDateTime.now());
		approval.setUpdatedBy(email); // Replace with actual user if available

		approvalRepository.save(approval);

		return approvalRepository.findByApproveBy(email).stream()
				.map(this::mapToDto)
				.collect(Collectors.toList());
	}


	// Helper methods
	private Approval mapToEntity(ApprovalDto dto) {
		Approval approval = new Approval();
		approval.setApprovalId(dto.getApprovalId());
		approval.setApprovalType(dto.getApprovalType());
		approval.setGatewayId(dto.getGatewayId());
		approval.setApproveBy(dto.getApproveBy());
		approval.setSortOrder(dto.getSortOrder());
		approval.setApprove(dto.isApprove());
		approval.setCreatedBy(dto.getCreatedBy());
		approval.setCreatedByEmail(dto.getCreatedByEmail());
		return approval;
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
}
