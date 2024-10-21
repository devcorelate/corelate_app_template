package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Process extends BaseEntity{

    @Id
    private Long processId;

    private Long templateId;

    private Long processTypeId;

    private String processName;

    private String processDescription;

}
