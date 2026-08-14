package com.deloitte.issue.dto;

import com.deloitte.issue.entity.Issue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueUpdateResponseDTO {
    private String message;
    private Issue issue;
}
