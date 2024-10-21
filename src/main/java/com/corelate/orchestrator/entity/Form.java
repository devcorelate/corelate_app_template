package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Form extends BaseEntity{

    @Id
    private Long formId;

    private Long processId;

    private String formName;

    private String formDescription;

}
