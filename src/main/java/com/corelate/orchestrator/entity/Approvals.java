package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Approvals extends BaseEntity{

    @Id
    private Long id;

    private Long gatewayId;

    private Long approveBy;

    private Long sortOrder;

    private boolean isApprove;

    private Long version;

    private LocalDateTime pruchaseAt;

}
