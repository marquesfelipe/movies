package com.fm.movies_api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IMDB {
    private  Double rating;
    private Integer votes;
    private Integer id;

}
