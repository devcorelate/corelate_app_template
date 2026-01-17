package com.corelate.orchestrator.service;

import com.corelate.orchestrator.dto.*;

import java.util.List;

public interface IWorkflowService {

	/**
	 * @param workflowTemplateDto - Workflow Template DTO (builder JSON, draft)
	 * @return Workflow Template Details
	 */
	WorkflowTemplateDto createTemplate(WorkflowTemplateDto workflowTemplateDto);

	/**
	 * @param workflowId - Workflow ID (e.g., DAQ1822)
	 * @param version    - Version number
	 * @return Workflow Template Details
	 */
	WorkflowTemplateDto getTemplate(String workflowId, Integer version);

	/**
	 * @param published - Optional filter for published templates
	 * @param q         - Optional free-text search (name/description)
	 * @return List of WorkflowTemplateDto Details
	 */
	List<WorkflowTemplateDto> listTemplates(Boolean published, String q);

	/**
	 * @param workflowTemplateDtoXml - Template XML/graph payload DTO
	 * @return boolean indicating if the update of Template XML/graph is successful or not
	 */
	boolean updateTemplateXml(WorkflowTemplateDtoXml workflowTemplateDtoXml);

	/**
	 * @param workflowTemplateDto - Template DTO (metadata/status catalogs/mappings)
	 * @return boolean indicating if the update of Template detail is successful or not
	 */
	boolean updateTemplate(WorkflowTemplateDto workflowTemplateDto);

	/**
	 * @param workflowId - Workflow ID (e.g., DAQ1822)
	 * @param version    - Version number
	 * @return boolean indicating if the delete of Template is successful or not
	 */
	boolean deleteTemplate(String workflowId, Integer version);

	/**
	 * Server-side validation for nodes, edges, status mappings, roles, and SLAs.
	 *
	 * @param workflowTemplateDto - Template DTO to validate
	 */
	void validateTemplate(WorkflowTemplateDto workflowTemplateDto);

	/**
	 * Publish a validated workflow template so new cases can use it.
	 *
	 * @param workflowId - Workflow ID (e.g., DAQ1822)
	 * @param version    - Version number
	 */
	void publishTemplate(String workflowId, Integer version);
}
