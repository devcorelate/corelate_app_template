package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Gateways extends BaseEntity{

    @Id
    private Long id;

    private String name;

    private String fromProcess;

    private String toProcess;

    private boolean withApproval;

    private Long approvalType;

    private String description;

}
