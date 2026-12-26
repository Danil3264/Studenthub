package com.studenthub.teacher;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherReviewRepository extends JpaRepository<TeacherReview, Long> {
    boolean existsByTeacherIdAndAuthorId(Long teacherId, Long authorId);
//    int getAVG
}
