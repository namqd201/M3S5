package com.tmdt.m3s5.repository;

import com.tmdt.m3s5.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
