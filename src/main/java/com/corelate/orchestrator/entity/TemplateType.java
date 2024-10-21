package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class TemplateType extends BaseEntity{

    @Id
    private Long templateTypeId;

    private String templateTypeName;

    private String templateTypeDescription;

}
