package com.studenthub.teacher.dto;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TeacherReviewResponse {
    private Long id;
    private Long teacherId;
    private Long authorId;

    private LocalDateTime createdAt;
    private String comment;
    private int teachingQuality; // 1..5
    private int clarity; // 1..5
    private int fairness;
}
