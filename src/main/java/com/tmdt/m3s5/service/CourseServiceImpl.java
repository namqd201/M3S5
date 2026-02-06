package com.tmdt.m3s5.service;

import com.tmdt.m3s5.dto.CourseResponse;
import com.tmdt.m3s5.entity.Course;
import com.tmdt.m3s5.mapper.CourseMapper;
import com.tmdt.m3s5.repository.CourseRepository;
import com.tmdt.m3s5.service.interfaces.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public Page<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction
    ) {

        // Safety check cho page
        if (page < 0) {
            page = 0;
        }

        // Safety check cho size
        if (size <= 0) {
            size = 10;
        }

        // Xác định field sort
        String sortField;
        if (sortBy == null || sortBy.trim().isEmpty()) {
            sortField = "id";
        } else {
            sortField = sortBy;
        }

        // Xác định direction
        Sort.Direction sortDirection =
                (direction == null) ? Sort.Direction.DESC : direction;

        // Tạo Sort
        Sort sort = Sort.by(sortDirection, sortField);

        // Tạo Pageable
        Pageable pageable = PageRequest.of(page, size, sort);

        // Lấy dữ liệu từ DB
        Page<Course> coursePage = courseRepository.findAll(pageable);

        // Map Page<Course> → Page<CourseResponse>
        return coursePage.map(courseMapper::toResponse);
    }
}
