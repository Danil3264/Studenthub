package com.studenthub.course;

import com.studenthub.course.dto.CourseResponse;
import com.studenthub.course.dto.CreateCourseRequest;
import com.studenthub.course.dto.UpdateCourseRequest;
import com.studenthub.teacher.Teacher;
import com.studenthub.teacher.TeacherRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public List<CourseResponse> getAllCourses(){
        List<Course> courses =  courseRepository.findAll();
        return courses.stream().map(this::courseResponseMapper).toList();
    }

    public CourseResponse getCourseById(Long id){
        Course course = courseRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id: " + id));
        return courseResponseMapper(course);
    }

    public CourseResponse createCourse(CreateCourseRequest request){
        Course course = new Course();
        Long teacherId = request.getTeacherId();
        Teacher teacher = teacherRepository.findById(teacherId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher with this id doesn't exist: " + teacherId));

        course.setTitle(request.getTitle());
        course.setCode(request.getCode());
        course.setTeacher(teacher);

        courseRepository.save(course);

        return courseResponseMapper(course);
    }

    public void deleteCourse(Long id){
        Course course = courseRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course with id: " + id + " doesn't exist"));
        courseRepository.delete(course);
    }

    public CourseResponse updateCourse(Long courseId, UpdateCourseRequest updateCourseRequest){
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course with this id doesn't exist: " + courseId));
        String newDescription = updateCourseRequest.getDescription();
        Long newTeacherId = updateCourseRequest.getTeacherId();
        String newTitle = updateCourseRequest.getTitle();

        if(newTeacherId != null){
            course.setTeacher(teacherRepository.findById(newTeacherId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher with this id doesn't exist: " + newTeacherId)));
        }
        if(newDescription != null){
            course.setDescription(newDescription);
        }
        if(newTitle != null){
            course.setTitle(newTitle);
        }
        courseRepository.save(course);

        return courseResponseMapper(course);
    }

    private CourseResponse courseResponseMapper(Course course){
        Teacher teacher = course.getTeacher();
        String teacherName = null;
        String teacherSurname = null;

        if(teacher != null){
            teacherName = teacher.getName();
            teacherSurname = teacher.getSurname();
        }

        return new CourseResponse(course.getId(), course.getTitle(), teacherName, teacherSurname, course.getCode(), course.getDescription());
    }


}
