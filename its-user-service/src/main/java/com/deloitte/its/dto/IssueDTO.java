
package com.deloitte.its.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueDTO {

    private int id;
    private int assigneeID;
    private int projectId;
    private int createdBy;
    private Date createdAt;
    private Date lastUpdatedAt;
    private String description;
    private String summary;
    private Priority priority;
    private Status status;
    private String sprint;
    private int storyPoint;
    private String tags;
    private Type type;
}
