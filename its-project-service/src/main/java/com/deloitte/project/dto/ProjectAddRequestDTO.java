
package com.deloitte.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO for adding a new project.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectAddRequestDTO {

    @NotBlank(message = "name is required")
    @Size(max = 255, message = "name must be 255 characters or fewer")
    private String name;

    @NotNull(message = "duration is required")
    @Positive(message = "duration must be a positive number of months")
    private Integer duration;

    @NotNull(message = "projectOwner is required")
    @Positive(message = "projectOwner must be a positive number")
    private Integer projectOwner;
}
