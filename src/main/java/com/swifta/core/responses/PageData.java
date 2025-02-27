package com.swifta.core.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageData<T> {
    private List<T> data;
    private int page;
    private int pageSize;
    private int beginIndex;
    private int endIndex;
    private Long totalRecords;
    private Long totalPages;

    public PageData(List<T> data, int page, int beginIndex, int endIndex) {
        this.data = data;
        this.page = page;
        this.beginIndex = beginIndex;
        this.endIndex = endIndex;
    }

    public PageData(List<T> data, int page, int beginIndex, int endIndex, Long totalRecords) {
        this.data = data;
        this.page = page;
        this.pageSize = data.size();
        this.beginIndex = beginIndex;
        this.endIndex = endIndex;
        this.totalRecords = totalRecords;
        this.totalPages = (totalRecords + pageSize - 1) / page;
    }

    public static <T> PageData<T> getDataFromPage(Page<T> page) {
        int currentIndex = page.getNumber() + 1;
        int beginIndex = Math.max(1, currentIndex - 5);
        int endIndex = Math.min(beginIndex + 10, page.getTotalPages());
        endIndex = Math.max(1, endIndex);
        return new PageData<>(page.getContent(), currentIndex, beginIndex, endIndex, page.getTotalElements());
    }

    public static <T> Page<T> getPageFromList(List<T> list, Pageable pageRequest) {
        int x = pageRequest.getPageNumber() * pageRequest.getPageSize();
        int y = Math.min(x + pageRequest.getPageSize(), list.size());
        List<T> subList = x < list.size() && !list.isEmpty() ?
                list.subList(x, y) : new ArrayList<>();
        return new PageImpl(subList, pageRequest, list.size());
    }
}
