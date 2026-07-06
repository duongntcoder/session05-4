package com.example.session04_1.service;

import com.example.session04_1.dto.CourseCreateRequest;
import com.example.session04_1.dto.CourseUpdateRequest;
import com.example.session04_1.dto.CourseResponse;
import com.example.session04_1.entity.Course;
import com.example.session04_1.entity.Instructor;
import com.example.session04_1.repository.CourseRepository;
import com.example.session04_1.repository.InstructorRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import com.example.session04_1.response.PageResponse;
import com.example.session04_1.entity.CourseStatus;
import com.example.session04_1.dto.CourseResponseV2;
import java.util.List;
@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseService(CourseRepository courseRepository,
                         InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    public Course createCourse(CourseCreateRequest request) {

        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, CourseUpdateRequest request) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Instructor not found"));

        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);

        return courseRepository.save(course);
    }

    public PageResponse<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction) {

        if (page < 0) {
            page = 0;
        }

        if (sortBy == null || sortBy.isBlank()) {
            sortBy = "id";
        }

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(direction, sortBy));

        Page<Course> coursePage = courseRepository.findAll(pageable);

        Page<CourseResponse> responsePage = coursePage.map(course -> {

            CourseResponse response = new CourseResponse();

            response.setId(course.getId());
            response.setTitle(course.getTitle());
            response.setStatus(course.getStatus().name());

            if (course.getInstructor() != null) {
                response.setInstructorName(
                        course.getInstructor().getName()
                );
            }

            return response;
        });

        return new PageResponse<>(
                responsePage.getContent(),
                responsePage.getNumber(),
                responsePage.getSize(),
                responsePage.getTotalElements(),
                responsePage.getTotalPages(),
                responsePage.isLast()
        );
    }
    public PageResponse<CourseResponse> getPagedCoursesByStatus(
        int page,
        int size,
        String sortBy,
        Sort.Direction direction,
        CourseStatus status) {

    if (page < 0) {
        page = 0;
    }

    if (sortBy == null || sortBy.isBlank()) {
        sortBy = "id";
    }

    Pageable pageable =
            PageRequest.of(page, size, Sort.by(direction, sortBy));

    Page<Course> coursePage =
            courseRepository.findAllByStatus(status, pageable);

    Page<CourseResponse> responsePage = coursePage.map(course -> {

        CourseResponse response = new CourseResponse();

        response.setId(course.getId());
        response.setTitle(course.getTitle());
        response.setStatus(course.getStatus().name());

        if (course.getInstructor() != null) {
            response.setInstructorName(course.getInstructor().getName());
        }

        return response;
    });

    return new PageResponse<>(
            responsePage.getContent(),
            responsePage.getNumber(),
            responsePage.getSize(),
            responsePage.getTotalElements(),
            responsePage.getTotalPages(),
            responsePage.isLast()
    );

}
    public List<CourseResponseV2> getAllCourseProjection() {
        return courseRepository.findAllCourseProjection();
    }
}