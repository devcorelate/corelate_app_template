package com.corelate.orchestrator.v2.dto;

import lombok.Data;

@Data
public class TaskBindingDto {

    private String elementId;
    private String elementType;
    private String name;
    private String appId;
    private String audience;
}