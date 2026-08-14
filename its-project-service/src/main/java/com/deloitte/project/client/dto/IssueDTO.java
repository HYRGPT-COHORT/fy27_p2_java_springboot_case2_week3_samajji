package com.deloitte.project.client.dto; // note: "clint" -> "client" typo

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueDTO {

    private Integer id;
    private Integer assigneeId;   // was assigneeID — camelCase convention
    private Integer projectId;
    private Integer createdBy;
    private Instant createdAt;
    private Instant lastUpdatedAt;
    private String description;
    private String summary;
    private Priority priority;
    private Status status;
    private String sprint;
    private int storyPoint;
    private String tags;
    private Type type;
}
