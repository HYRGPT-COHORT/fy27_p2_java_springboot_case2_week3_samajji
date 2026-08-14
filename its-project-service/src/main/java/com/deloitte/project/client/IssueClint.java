package com.deloitte.project.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.project.client.dto.IssueDTO;

/**
 * Feign client for Issue Service.
 */
@FeignClient(name="its-issue-service", contextId = "issueQueryClient")
public interface  IssueClint {
	
	@GetMapping("/api/v1/issues/project/{id}")
    public List<IssueDTO> getIssuesByProjectId(@PathVariable int id);

}
