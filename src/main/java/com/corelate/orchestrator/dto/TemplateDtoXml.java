package com.corelate.orchestrator.dto;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlCData;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TemplateDtoXml {
    @JacksonXmlProperty(localName = "TemplateId")
    private Long templateId;

    @JacksonXmlProperty(localName = "TemplateName")
    private String templateName;

    @JacksonXmlProperty(localName = "TemplateType")
    private String templateType;

    @JacksonXmlProperty(localName = "FileName")
    private String fileName;

    @JacksonXmlCData
    @JacksonXmlProperty(localName = "TemplateXml")
    private String templateXml;

    @JacksonXmlProperty(localName = "TemplateDescription")
    private String templateDescription;

    @JacksonXmlProperty(localName = "Version")
    private Long version;

    @JacksonXmlProperty(localName = "CreatedAt")
    private LocalDateTime createdAt;

    @JacksonXmlProperty(localName = "CreatedBy")
    private String createdBy;

    @JacksonXmlProperty(localName = "Publish")
    private boolean publish;

}
