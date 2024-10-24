package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Approval extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "native")
    @GenericGenerator(name = "native")
    private Long approvalId;

    private String approvalType;

    private Long gatewayId;

    private Long approveBy;

    private Long sortOrder;

    private boolean isApprove;

}
