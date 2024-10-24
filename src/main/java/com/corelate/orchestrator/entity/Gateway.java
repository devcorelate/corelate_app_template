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

    private boolean withApproval;

    private String description;

}
