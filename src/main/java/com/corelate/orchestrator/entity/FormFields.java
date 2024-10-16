package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class FormFields extends BaseEntity{

    @Id
    private Long id;

    private Long formId;

    private String fieldType;

    private Long fieldOrder;

}
