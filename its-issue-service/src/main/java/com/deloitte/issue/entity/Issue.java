package com.deloitte.issue.entity;

import java.util.Date;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Issue entity representing an issue in the system.
 */
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "issues")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "my_seq_gen")
    @SequenceGenerator(name = "my_seq_gen", sequenceName = "user_id_sequence", initialValue = 1001, allocationSize = 1)
    @Column(name = "id")
    private int id;   
    
    @NotNull(message = "projectId is required")
    @Positive(message = "projectId must be a positive number")
    private Integer projectId;

    @NotNull(message = "createdBy is required")
    @Positive(message = "createdBy must be a positive number")
    private Integer createdBy;

    // assignee is optional (unassigned issue), but if given it must be positive
    @Positive(message = "assigneeID must be a positive number")
    private Integer assigneeID;

    @CreatedDate
    private Date createdAt;

    @LastModifiedDate
    private Date lastUpdatedAt;

    @Size(max = 2000, message = "description must be 2000 characters or fewer")
    private String description;

    @NotBlank(message = "summary is required")
    @Size(max = 255, message = "summary must be 255 characters or fewer")
    private String summary;

    @NotNull(message = "priority is required")
    @Enumerated(EnumType.STRING)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    private Status status;   // often defaulted server-side, so not @NotNull

    @Size(max = 100, message = "sprint must be 100 characters or fewer")
    private String sprint;

    @PositiveOrZero(message = "storyPoint cannot be negative")
    private Integer storyPoint;

    @Size(max = 500, message = "tags must be 500 characters or fewer")
    private String tags;

    @NotNull(message = "type is required")
    @Enumerated(EnumType.STRING)
    private Type type;
}
