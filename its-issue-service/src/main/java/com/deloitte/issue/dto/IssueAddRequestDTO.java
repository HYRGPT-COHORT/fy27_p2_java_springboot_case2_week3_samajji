package com.deloitte.issue.dto;

import com.deloitte.issue.entity.Priority;
import com.deloitte.issue.entity.Type;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO for adding a new issue.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueAddRequestDTO {

    // optional — a new issue can be unassigned — but if given, must be valid
    @Positive(message = "assigneeId must be a positive number")
    private Integer assigneeId;

    @NotNull(message = "projectId is required")
    @Positive(message = "projectId must be a positive number")
    private Integer projectId;

    @NotNull(message = "createdBy is required")
    @Positive(message = "createdBy must be a positive number")
    private Integer createdBy;

    @NotBlank(message = "summary is required")
    @Size(max = 255, message = "summary must be 255 characters or fewer")
    private String summary;

    @Size(max = 2000, message = "description must be 2000 characters or fewer")
    private String description;

    @NotNull(message = "priority is required")
    private Priority priority;

    @NotNull(message = "type is required")
    private Type type;

    @Size(max = 100, message = "sprint must be 100 characters or fewer")
    private String sprint;

    @PositiveOrZero(message = "storyPoint cannot be negative")
    private Integer storyPoint;

    @Size(max = 500, message = "tags must be 500 characters or fewer")
    private String tags;
}