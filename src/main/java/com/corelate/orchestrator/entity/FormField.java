package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class FormField extends BaseEntity{

    @Id
    private Long formFieldId;

    private Long formId;

    private Long fieldType;

    private Long fieldOrder;

}
