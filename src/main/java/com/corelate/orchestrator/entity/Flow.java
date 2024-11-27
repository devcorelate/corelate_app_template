package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Flow extends BaseEntity{

    @Id
    private String flowId;

    private Long templateId;

    private String fromProcess;

    private String toProcess;

    private Integer step;

}
