package com.tmdt.m3s5.controller;

import com.tmdt.m3s5.dto.CourseResponse;
import com.tmdt.m3s5.service.interfaces.CourseService;
import com.tmdt.m3s5.wrapper.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<CourseResponse>>> getCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction
    ) {

        Page<CourseResponse> result =
                courseService.getPagedCourses(page, size, sortBy, direction);

        return ResponseEntity.ok(
                ApiResponse.success(result)
        );
    }
}
