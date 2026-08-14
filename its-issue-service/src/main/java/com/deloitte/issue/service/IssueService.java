package com.deloitte.issue.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.issue.dto.IssueAddRequestDTO;
import com.deloitte.issue.dto.IssueUpdateRequestDTO;
import com.deloitte.issue.entity.Issue;
import com.deloitte.issue.entity.Priority;
import com.deloitte.issue.entity.Status;
import com.deloitte.issue.entity.Type;
import com.deloitte.issue.exceptions.IssueNotFoundException;

/**
 * Service interface for issue operations.
 */
public interface IssueService {
	
	public List<Issue> getAllIssues();
	
	public Issue getIssueById(int id) throws IssueNotFoundException;
	
	public Issue addIssue(IssueAddRequestDTO issue) throws IssueNotFoundException;
	
	public Issue updateIssue(IssueUpdateRequestDTO issue, int id) throws IssueNotFoundException;
	
	public void deleteIssue(int id) throws IssueNotFoundException;
	
	public List<Issue> getByProjectId(int id);
		
	public List<Issue> getByAssigneeId(int id);
	
	public List<Issue> getByPriority(Priority priority);
	
	public List<Issue> getByType(Type type);
	
	public List<Issue> getByStatus(Status status);
	
	public List<Issue> getByCreatedBy(int createdBy);
	
	public List<Issue> serachBySummaryDescriptionTags(String keyword);

}
