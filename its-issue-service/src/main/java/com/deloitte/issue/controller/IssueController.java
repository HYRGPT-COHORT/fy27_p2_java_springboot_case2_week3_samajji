package com.deloitte.issue.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.deloitte.issue.dto.IssueAddRequestDTO;
import com.deloitte.issue.dto.IssueAddResponseDTO;
import com.deloitte.issue.dto.IssueUpdateRequestDTO;
import com.deloitte.issue.dto.IssueUpdateResponseDTO;
import com.deloitte.issue.entity.Issue;
import com.deloitte.issue.service.IssueServiceImpl;

import jakarta.validation.Valid;

/**
 * REST controller for issue management endpoints.
 */
@RestController
@RequestMapping("/api/v1/issues")
public class IssueController {

    private static final Logger log = LoggerFactory.getLogger(IssueController.class);
    private final IssueServiceImpl issueService;

    public IssueController(IssueServiceImpl issueService) {
        this.issueService = issueService;
    }

    /**
     * Get all issues.
     * @return list of all issues
     */
    @GetMapping("/all")
    public List<Issue> getAllIssues() {
        log.info("API call: GET /api/v1/issues/all - retrieving all issues");
        List<Issue> issues = issueService.getAllIssues();
        log.debug("Retrieved {} issues", issues.size());
        return issues;
    }

    @GetMapping("/{id}")
    public Issue getIssueById(@PathVariable int id) {
        return issueService.getIssueById(id);   // throws IssueNotFoundException -> 404, handled
    }

    @GetMapping("/project/{id}")
    public List<Issue> getIssuesByProjectId(@PathVariable int id) {
        return issueService.getByProjectId(id);
    }

    @GetMapping("/owner/{id}")
    public List<Issue> getIssuesByOwnerId(@PathVariable int id) {
        return issueService.getByCreatedBy(id);
    }

    @GetMapping("/assignee/{id}")
    public List<Issue> getIssuesByAssigneeId(@PathVariable int id) {
        return issueService.getByAssigneeId(id);
    }

    @PostMapping("/add")
    public ResponseEntity<IssueAddResponseDTO> addIssue(@Valid @RequestBody IssueAddRequestDTO dto) {
        Issue issue = issueService.addIssue(dto);

        IssueAddResponseDTO dtoResponse = new IssueAddResponseDTO();
        dtoResponse.setIssue(issue);
        dtoResponse.setMessage("Successfully Added");
        return ResponseEntity.status(HttpStatus.CREATED).body(dtoResponse);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<IssueUpdateResponseDTO> updateIssue(
            @Valid @RequestBody IssueUpdateRequestDTO dto, @PathVariable int id) {
        Issue issue = issueService.updateIssue(dto, id);   // throws IssueNotFoundException -> 404, handled

        IssueUpdateResponseDTO dtoResponse = new IssueUpdateResponseDTO();
        dtoResponse.setIssue(issue);
        dtoResponse.setMessage("Successfully Updated");
        return ResponseEntity.status(HttpStatus.OK).body(dtoResponse);
    }
}
