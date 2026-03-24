package org.example.tftatics.common.api;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PageResponse<T> {
    List<T> data;
    Integer pageSize;
    Integer totalPages;
    Long totalElements;
    Integer currentPage;
}
