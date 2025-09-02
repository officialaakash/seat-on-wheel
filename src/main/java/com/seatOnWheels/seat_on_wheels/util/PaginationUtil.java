package com.seatOnWheels.seat_on_wheels.util;

import com.seatOnWheels.seat_on_wheels.dto.commondtos.PaginatedResponseDTO;
import org.springframework.data.domain.Page;

import java.util.Collections;
import java.util.List;

public class PaginationUtil {
    public static <T> PaginatedResponseDTO<T> createPaginatedResponse(Page<?> page, List<T> dtos) {
        return PaginatedResponseDTO.<T>builder().
                data(dtos)
                .currentPage(page.getNumber() + 1)
                .pageLimit(page.getSize())
                .totalItems(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }

    public static <T> PaginatedResponseDTO<T> emptyResponse() {
        return PaginatedResponseDTO.<T>builder()
                .data(Collections.emptyList())
                .currentPage(0)
                .pageLimit(0)
                .totalItems(0)
                .totalPages(0)
                .last(true)
                .build();
    }
}