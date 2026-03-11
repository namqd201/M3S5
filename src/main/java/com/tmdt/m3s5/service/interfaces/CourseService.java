package com.tmdt.m3s5.service.interfaces;

import com.tmdt.m3s5.dto.CourseResponse;
import com.tmdt.m3s5.dto.PageResponse;
import com.tmdt.m3s5.entity.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

public interface CourseService {
    PageResponse<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            CourseStatus status
    );
    PageResponse<CourseResponse> searchCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            CourseStatus status,
            String keyword
    );
}
