package com.fm.movies_api.service;



import com.fm.movies_api.model.Movie;

import java.util.List;
import java.util.Optional;

public interface IMovieService {

    Optional<Movie> findByID(String id);

    Optional<List<Movie>> findByTitle(String title) throws InterruptedException;
}
