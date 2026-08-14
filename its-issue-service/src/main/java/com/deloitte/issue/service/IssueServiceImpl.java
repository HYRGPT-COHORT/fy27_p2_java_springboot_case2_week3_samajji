package com.deloitte.issue.service;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import com.deloitte.issue.dto.IssueAddRequestDTO;
import com.deloitte.issue.dto.IssueUpdateRequestDTO;
import com.deloitte.issue.entity.Issue;
import com.deloitte.issue.entity.Priority;
import com.deloitte.issue.entity.Status;
import com.deloitte.issue.entity.Type;
import com.deloitte.issue.exceptions.GlobalExceptionHandler;
import com.deloitte.issue.exceptions.IssueNotFoundException;
import com.deloitte.issue.repositroy.IssueRepository;

/**
 * Service implementation for issue operations.
 */
@Service
public class IssueServiceImpl implements IssueService {
	
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);
    private final IssueRepository issueRepository;
    private final MessageSource messageSource;

    public IssueServiceImpl(IssueRepository issueRepository, MessageSource messageSource) {
        this.issueRepository = issueRepository;
        this.messageSource = messageSource;
    }

    @Override
    public List<Issue> getAllIssues() {
        return issueRepository.findAll();   
    }

    @Override
    public Issue getIssueById(int id) {
        return issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException(
                        messageSource.getMessage("error.issue.not.found", new Object[]{id}, Locale.getDefault())));  
    }

    @Override
    public Issue addIssue(IssueAddRequestDTO dto) {
        Issue issue = new Issue();
        issue.setAssigneeID(dto.getAssigneeId());
        issue.setProjectId(dto.getProjectId());
        issue.setDescription(dto.getDescription());
        issue.setSummary(dto.getSummary());
        issue.setPriority(dto.getPriority());
        issue.setType(dto.getType());
        issue.setCreatedBy(dto.getCreatedBy());
        issue.setSprint(dto.getSprint());
        issue.setStoryPoint(dto.getStoryPoint());
        issue.setTags(dto.getTags());

        return issueRepository.save(issue);   
    }

    @Override
    public Issue updateIssue(IssueUpdateRequestDTO dto, int id) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException(
                        messageSource.getMessage("error.issue.not.found", new Object[]{id}, Locale.getDefault())));  

        issue.setAssigneeID(dto.getAssigneeId());
        issue.setProjectId(dto.getProjectId());
        issue.setDescription(dto.getDescription());
        issue.setSummary(dto.getSummary());
        issue.setPriority(dto.getPriority());
        issue.setType(dto.getType());
        issue.setCreatedBy(dto.getCreatedBy());
        issue.setSprint(dto.getSprint());
        issue.setStoryPoint(dto.getStoryPoint());
        issue.setTags(dto.getTags());

        return issueRepository.save(issue);
    }

    @Override
    public void deleteIssue(int id) {
        if (!issueRepository.existsById(id)) {
            throw new IssueNotFoundException(
                    messageSource.getMessage("error.issue.not.found", new Object[]{id}, Locale.getDefault()));  
        }
        issueRepository.deleteById(id);
    }


    @Override
    public List<Issue> getByProjectId(int id) {
        return issueRepository.findByProjectId(id);
    }

    @Override
    public List<Issue> getByAssigneeId(int id) {
        return issueRepository.findByAssigneeID(id);
    }

    @Override
    public List<Issue> getByPriority(Priority priority) {
        return issueRepository.findByPriority(priority);
    }

    @Override
    public List<Issue> getByType(Type type) {
        return issueRepository.findByType(type);
    }

    @Override
    public List<Issue> getByStatus(Status status) {
        return issueRepository.findByStatus(status);
    }

    @Override
    public List<Issue> getByCreatedBy(int createdBy) {
        return issueRepository.findByCreatedBy(createdBy);
    }

    @Override
    public List<Issue> serachBySummaryDescriptionTags(String keyword) {
        return issueRepository.findByTagsDescriptionSummary(keyword);
    }

}
