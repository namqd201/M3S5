package com.tmdt.m3s5.service;

import com.tmdt.m3s5.dto.CourseResponse;
import com.tmdt.m3s5.dto.PageResponse;
import com.tmdt.m3s5.entity.Course;
import com.tmdt.m3s5.entity.CourseStatus;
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
    public PageResponse<CourseResponse> getPagedCourses(
            int page,
            int size,
            String sortBy,
            Sort.Direction direction,
            CourseStatus status
    ) {

        if (page < 0) {
            page = 0;
        }

        if (size <= 0) {
            size = 10;
        }

        String sortField = (sortBy == null || sortBy.trim().isEmpty())
                ? "id"
                : sortBy;

        Sort.Direction sortDirection =
                (direction == null) ? Sort.Direction.DESC : direction;

        Sort sort = Sort.by(sortDirection, sortField);

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Course> coursePage =
                courseRepository.findAllByStatus(status, pageable);

        Page<CourseResponse> dtoPage =
                coursePage.map(courseMapper::toResponse);

        return PageResponse.<CourseResponse>builder()
                .items(dtoPage.getContent())
                .page(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .totalItems((int) dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .last(dtoPage.isLast())
                .build();
    }

    @Override
    public PageResponse<CourseResponse> searchCourses(int page, int size, String sortBy, Sort.Direction direction, CourseStatus status, String keyword) {
        if (page < 0) {
            page = 0;
        }

        if (size <= 0) {
            size = 10;
        }

        Pageable pageable;

        if (sortBy == null || direction == null) {

            pageable = PageRequest.of(page, size);

        } else {

            Sort sort = Sort.by(direction, sortBy);
            pageable = PageRequest.of(page, size, sort);

        }

        Page<CourseResponse> dtoPage =
                courseRepository.searchCourses(status, keyword, pageable);

        return PageResponse.<CourseResponse>builder()
                .items(dtoPage.getContent())
                .page(dtoPage.getNumber())
                .size(dtoPage.getSize())
                .totalItems((int) dtoPage.getTotalElements())
                .totalPages(dtoPage.getTotalPages())
                .last(dtoPage.isLast())
                .build();
    }
}
