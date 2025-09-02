package com.amazon.controller;


import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.amazon.model.Movie;
import com.amazon.repositories.MovieRepository;
import com.amazon.service.TMDBService;

@RestController
public class TMDBController {

	private final TMDBService tmdbService;
	 private final MovieRepository movieRepository;

	public TMDBController(TMDBService tmdbService,MovieRepository movieRepository) {
		super();
		this.tmdbService = tmdbService;
		this.movieRepository=movieRepository;
	}
	 @GetMapping("/fetch")
	    public List<Movie> getMovies() {
	        return movieRepository.findAll();
	    }
	 
	@GetMapping("/movies/popular")
    public String getPopularMovies() throws Exception {
         tmdbService.getPopularMovies();
         
         return "Movie are fetched successfully";
    }
	
	@GetMapping("/getMovies")
	public List<Movie> getHomeMovies() throws Exception{
		
		List<Movie> movie=tmdbService.getMovies();
		
		return movie;
	}
	
	
	@GetMapping("/movies/{id}")
    public Movie getMoviesById(@PathVariable("id") int id) throws Exception {
		Movie movie = tmdbService.getMoviesById(id);
            return movie;
        
    }
	@GetMapping("/movie/{id}")
    public Movie getMovieById(@PathVariable("id") int id) throws Exception {
		Movie movie = tmdbService.getMovie(id);
            return movie;
        
    }
    @GetMapping("/movies/search")
    public String searchMovies(@RequestParam String query) {
        return tmdbService.searchMovies(query);
    }
	
}
