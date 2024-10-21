package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Approval extends BaseEntity{

    @Id
    private Long approvalId;

    private Long gatewayId;

    private Long approveBy;

    private Long sortOrder;

    private boolean isApprove;

}
