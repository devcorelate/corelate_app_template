package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class FormValue extends BaseEntity{

    @Id
    private Long fieldValueId;

    private Long formFieldId;

    private String formFieldValue;

    private String status;

}
