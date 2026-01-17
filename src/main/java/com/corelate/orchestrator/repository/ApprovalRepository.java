package com.corelate.orchestrator.repository;

import com.corelate.orchestrator.entity.Approval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApprovalRepository extends JpaRepository<Approval, String> {
	List<Approval> findByGatewayId(String gatewayId);

	Optional<Approval> findByApprovalId(Long approvalId);

	List<Approval> findByApproveBy(String email);

	List<Approval> findByGatewayIdAndApproveBy(String gatewayId, String approveBy);

	List<Approval> findByGatewayIdAndSessionId(String gatewayId, String sessionId);
}