package com.corelate.orchestrator.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class ApplicationConfigDto {

	private String formId;

	private String title;

	private String message;

	private String description;

	private String selectedForm;

	private String taskType;

	private String approvalType;

	private String successRedirect;

	private String failRedirect;

	private List<String> users = new ArrayList<>();

	private List<String> actions = new ArrayList<>();
}
