package com.fm.movies_api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Awards {

    private Integer wins;
    private Integer nominations;
    private String text;
}
