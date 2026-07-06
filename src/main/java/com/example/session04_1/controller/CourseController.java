package com.example.session04_1.controller;

import com.example.session04_1.dto.CourseCreateRequest;
import com.example.session04_1.dto.CourseResponse;
import com.example.session04_1.dto.CourseUpdateRequest;
import com.example.session04_1.response.ApiResponse;
import com.example.session04_1.response.PageResponse;
import com.example.session04_1.service.CourseService;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.session04_1.entity.CourseStatus;
import com.example.session04_1.dto.CourseResponseV2;
import java.util.List;
@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }
    @GetMapping("/projection")
    public ResponseEntity<ApiResponse<List<CourseResponseV2>>> getCourseProjection() {

        List<CourseResponseV2> data = courseService.getAllCourseProjection();

        ApiResponse<List<CourseResponseV2>> response =
                new ApiResponse<>(
                        true,
                        "Get courses successfully",
                        data
                );

        return ResponseEntity.ok(response);
    }
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getAllCourses(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size,

            @RequestParam(required = false) String sortBy,

            @RequestParam(defaultValue = "DESC") Sort.Direction direction,

            @RequestParam(defaultValue = "ACTIVE") CourseStatus status
    ) {

        PageResponse<CourseResponse> data =
                courseService.getPagedCoursesByStatus(
                        page,
                        size,
                        sortBy,
                        direction,
                        status
                );

        ApiResponse<PageResponse<CourseResponse>> response =
                new ApiResponse<>(
                        true,
                        "Get courses successfully",
                        data
                );

        return ResponseEntity.ok(response);
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> create(
            @RequestBody CourseCreateRequest request) {

        courseService.createCourse(request);

        ApiResponse<Void> response =
                new ApiResponse<>(
                        true,
                        "Course created successfully",
                        null
                );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> update(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest request) {

        courseService.updateCourse(id, request);

        ApiResponse<Void> response =
                new ApiResponse<>(
                        true,
                        "Course updated successfully",
                        null
                );

        return ResponseEntity.ok(response);
    }
}