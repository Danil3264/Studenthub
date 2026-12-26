package com.studenthub.teacher.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateTeacherReviewRequest {
    @NotNull
    private Long userId; //anyone can send any userId - must be fixed in future

    @Min(1) @Max(5)
    private int teachingQuality;
    @Min(1) @Max(5)
    private int clarity;
    @Min(1) @Max(5)
    private int fairness;

    @NotBlank
    @Size(max = 2000)
    private String comment;
}
