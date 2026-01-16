package com.fm.movies_api.controller;


import com.fm.movies_api.model.Movie;
import com.fm.movies_api.service.IMovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MoviesController {

    private final IMovieService movieService;

    public MoviesController(IMovieService movieService){
        this.movieService =  movieService;
    }

    @GetMapping(path = {"/{id}"})
    public ResponseEntity<Movie> findByID(@PathVariable String id){
        return movieService.findByID(id)
                .map(record -> ResponseEntity.ok().body(record))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<List<Movie>> findByTitle(@RequestParam String title) throws InterruptedException {
        return movieService.findByTitle(title)
                .map(record -> ResponseEntity.ok().body(record))
                .orElse(ResponseEntity.notFound().build());
    }


}
