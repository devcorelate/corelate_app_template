package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class TemplateTypes extends BaseEntity{

    @Id
    private Long id;

    private String name;

    private String description;

}
