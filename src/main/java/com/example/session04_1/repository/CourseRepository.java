package com.example.session04_1.repository;

import com.example.session04_1.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.session04_1.entity.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.session04_1.dto.CourseResponseV2;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
public interface CourseRepository extends JpaRepository<Course, Long> {
    @Query("""
        SELECT c
        FROM Course c
        WHERE c.status = :status
        """)
    Page<Course> findAllByStatus(
            @Param("status") CourseStatus status,
            Pageable pageable
    );
    @Query("""
       SELECT new com.example.session04_1.dto.CourseResponseV2(
           c.id,
           c.title,
           c.status
       )
       FROM Course c
       """)
    List<CourseResponseV2> findAllCourseProjection();
}