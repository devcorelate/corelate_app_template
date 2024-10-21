package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Gateway extends BaseEntity{

    @Id
    private Long gatewayId;

    private Long processId;

    private String gatewayName;

    private String fromProcess;

    private String toProcess;

    private boolean withApproval;

    private Long approvalType;

    private String description;

}
