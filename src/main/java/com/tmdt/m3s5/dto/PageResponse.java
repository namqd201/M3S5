package com.tmdt.m3s5.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PageResponse<T> {

    private List<T> items;

    private int page;

    private int size;

    private int totalItems;

    private int totalPages;

    private boolean last;

}
