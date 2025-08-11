package com.seatOnWheels.seat_on_wheels.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PaginatedResponseDTO<T> {
    private List<T> data;
    private int currentPage;
    private int pageLimit;
    private long totalItems;
    private int totalPages;
    private boolean last;
}

