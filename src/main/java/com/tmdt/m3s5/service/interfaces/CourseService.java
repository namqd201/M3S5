package com.tmdt.m3s5.service.interfaces;

import com.tmdt.m3s5.dto.CourseResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

public interface CourseService {
    Page<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    );
}
