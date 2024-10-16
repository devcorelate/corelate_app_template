package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Contents extends BaseEntity{

    @Id
    private Long id;

    private Long typeId;

    private String template;

    private String processType;

    private String listId;

    private Long formId;

    private Long gatewayId;

}
