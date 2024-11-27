package com.corelate.orchestrator.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class PageDto {

    private String pageId;

    private String pageTitle;

    private String processId;

    private String pageDescription;

}
