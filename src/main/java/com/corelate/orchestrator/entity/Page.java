package com.corelate.orchestrator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @ToString @AllArgsConstructor @NoArgsConstructor
public class Page extends BaseEntity{

    @Id
    private String pageId;

    private String processId;

    private String pageTitle;

    private String pageDescription;

}
