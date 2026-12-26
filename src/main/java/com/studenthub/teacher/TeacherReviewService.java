package com.studenthub.teacher;

import com.studenthub.teacher.dto.TeacherResponse;
import org.springframework.stereotype.Service;

@Service
public class TeacherReviewService {
    public void createTeacherReview(){

    }

    private TeacherResponse teacherResponseMapper(Teacher teacher){
        return new TeacherResponse(teacher.getName(), teacher.getSurname(), teacher.getId(),  teacher.getTitle(), teacher.getEmail(), teacher.getDepartment());
    }
}
