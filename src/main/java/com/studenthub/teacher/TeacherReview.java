package com.studenthub.teacher;

import com.studenthub.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
@Entity
@Table(name = "teacher_reviews", uniqueConstraints = @UniqueConstraint(name = "uk_teacher_review_teacher_author", columnNames = {"teacher_id", "user_id"}))
public class TeacherReview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn
    private Teacher teacher;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn
    private User author;

    @Column(length = 2000)
    private String comment;

    @Column(nullable = false)
    private int teachingQuality; // 1..5

    @Column(nullable = false)
    private int clarity; // 1..5

    @Column(nullable = false)
    private int fairness;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
