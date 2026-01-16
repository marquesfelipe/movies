package com.fm.movies_api.service;


import com.fm.movies_api.model.Movie;
import com.fm.movies_api.repository.MovieRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class MovieService implements IMovieService{

    private MovieRepository movieRepository;

    private MongoTemplate mongoTemplate;

    @Override
    public Optional<Movie> findByID(String id) {
        return movieRepository.findById(id);
    }

    @Override
    public Optional<List<Movie>> findByTitle(String title) throws InterruptedException {
        log.info("find movies by title");
        Query query = new Query();
        query.limit(10);
        query.addCriteria(Criteria.where("title").regex(title));
        List<Movie> movies = mongoTemplate.find(query, Movie.class);
        return Optional.of(movies);
    }
}
