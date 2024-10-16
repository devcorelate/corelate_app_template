package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class FormValues extends BaseEntity{

    @Id
    private Long id;

    private Long fieldId;

    private String value;

    private String status;

}
