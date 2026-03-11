package com.tmdt.m3s5.repository;

import com.tmdt.m3s5.dto.CourseResponse;
import com.tmdt.m3s5.entity.Course;
import com.tmdt.m3s5.entity.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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
       SELECT
            c.id,
            c.title,
            c.description,
            c.status
       FROM Course c
       WHERE (:status IS NULL OR c.status = :status)
       AND (:keyword IS NULL OR LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%')))
       """)
    Page<CourseResponse> searchCourses(
            @Param("status") CourseStatus status,
            @Param("keyword") String keyword,
            Pageable pageable
    );
}
