package com.fm.movies_api.repository;


import com.fm.movies_api.model.Movie;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MovieRepository extends MongoRepository<Movie, String> {

    List<Movie> findByTitle(String title);
}
