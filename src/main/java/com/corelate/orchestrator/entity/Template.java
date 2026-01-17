package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Template extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "native")
    @GenericGenerator(name = "native")
    private Long id;

    private Long templateId;

    private String templateName;

    private String templateType;

    private String fileName;

    private String templateDescription;

    private Long version;

    private LocalDateTime purchaseAt;

    private boolean isPublish;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    private String xmlData;

}
