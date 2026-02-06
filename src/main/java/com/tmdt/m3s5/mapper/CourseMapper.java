package com.tmdt.m3s5.mapper;

import com.tmdt.m3s5.dto.CourseResponse;
import com.tmdt.m3s5.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper  {
    public CourseResponse toResponse(Course course) {
        if (course == null) {
            return null;
        }

        return CourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .description(course.getDescription())
                .build();
    }
}
