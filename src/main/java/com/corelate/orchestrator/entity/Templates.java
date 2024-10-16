package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Templates extends BaseEntity{

    @Id
    private Long id;

    private String name;

    private Long typeId;

    private String fileName;

    private String description;

    private Long version;

    private LocalDateTime purchaseAt;

}
