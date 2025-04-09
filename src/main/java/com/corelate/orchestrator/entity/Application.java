package com.corelate.orchestrator.entity;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Application {

	@Id
	private String taskId;

	private Long templateId;

	private String title;

	private String message;

	private String description;

	private String selectedForm;

	private String taskType;

	private String approvalType;

	private String successRedirect;

	private String failRedirect;

	@ElementCollection // Maps a list of primitive types
	private List<String> users;

	@ElementCollection
	private List<String> actions;

}
