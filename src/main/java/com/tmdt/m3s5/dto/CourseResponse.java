package com.tmdt.m3s5.dto;

import com.tmdt.m3s5.entity.CourseStatus;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponse {

    private Long id;
    private String title;
    private String description;
    private CourseStatus status;
}