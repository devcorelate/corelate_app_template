package com.corelate.orchestrator.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class ProcessType extends BaseEntity{

    @Id
    private Long processTypeId;

    private String processTypeName;

    private String processDescription;

}
