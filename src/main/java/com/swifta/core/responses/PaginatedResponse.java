package com.swifta.core.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginatedResponse<T> {
    private long totalRecords;
    private long totalPages;
    private int page;
    private int pageSize;
    private boolean isLast;
    private boolean isFirst;
    private List<T> content;
}
