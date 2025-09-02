package com.amazon.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;



	
	import org.springframework.web.reactive.function.client.WebClient;
	import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.amazon.model.Movie;
import com.amazon.repositories.MovieRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

	@Service
	public class TMDBService {
		
		private final WebClient webClient;
		private final MovieRepository movieRepository;
		private final ObjectMapper objectMapper;
		
		
		
		

	    ;
	    private final String apiKey = "a05a4a93b002069281f8a19f21887b32"; // Replace with your actual API key

	    

	    public TMDBService(WebClient webClient, MovieRepository movieRepository, ObjectMapper objectMapper) {
			super();
			this.webClient = webClient;
			this.movieRepository = movieRepository;
			this.objectMapper = objectMapper;
		}



		public void getPopularMovies() throws Exception {
	        try {
	            String response= webClient.get()
	                    .uri(uriBuilder -> uriBuilder
	                            .path("/movie/popular")
	                            .queryParam("api_key", apiKey)
	                            .build())
	                    .retrieve()
	                    .bodyToMono(String.class)
	                    .block(); // Blocking for simplicity (avoid in reactive applications)
	            
	            JsonNode rootNode=objectMapper.readTree(response);
	            JsonNode moviesNode=rootNode.path("results");
	            
	            List<Movie> movies = new ArrayList<>();
	             
	            for(JsonNode movieNode:moviesNode) {
	            	Movie movie = new Movie();
	            	movie.setMovieId(movieNode.path("id").asInt());
	            	movie.setTitle(movieNode.path("title").asText());
	            	movie.setDescription(movieNode.path("overview").asText());
	            	 movie.setImageUrl("https://image.tmdb.org/t/p/w500" + movieNode.path("poster_path").asText());
	                 movie.setReleaseDate(parseReleaseDate(movieNode.path("release_date").asText()));
	                 movie.setDuration(120);  // Placeholder for duration; adjust as needed
	                 movie.setGenre("Unknown");  // Placeholder for genre; you can expand this
	                 movie.setVideoUrl("https://www.youtube.com/watch?v=dQw4w9WgXcQ"); // Placeholder for video URL

	            	
	                 movies.add(movie);
	            }

	            // Save the movies to the database
	            movieRepository.saveAll(movies);
	            System.out.println(movies.size() + " movies saved successfully!");


	            
	        } catch (WebClientResponseException e) {
	            // Handle HTTP errors
	            System.err.println("Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
	            throw e;
	        } catch (Exception e) {
	            // Handle other errors
	            System.err.println("Unexpected error: " + e.getMessage());
	            throw e;
	        }
	    }
	
		public Movie getMoviesById(int movieId) throws Exception {

	        try {
	            // Fetch movie from the database
	            Movie movie = movieRepository.findById(movieId)
	                    .orElseThrow(() -> new Exception("Movie not found in the database"));

	            // Return the movie object
	            return movie;

	        } catch (Exception e) {
	            // Handle database errors
	            System.err.println("Error: " + e.getMessage());
	            throw new Exception("Unexpected error occurred: " + e.getMessage());
	        }
	    }
		  



	
	public String searchMovies(String query) {
        try {
            return webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/search/movie")
                            .queryParam("api_key", apiKey)
                            .queryParam("query",query)
                            .build())
                    .retrieve()
                    .bodyToMono(String.class)
                    .block(); // Blocking for simplicity (avoid in reactive applications)
        } catch (WebClientResponseException e) {
            // Handle HTTP errors
            System.err.println("Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
            throw e;
        } catch (Exception e) {
            // Handle other errors
            System.err.println("Unexpected error: " + e.getMessage());
            throw e;
        }
    }
	
	 private LocalDate parseReleaseDate(String releaseDateStr) {
	        try {
	            return LocalDate.parse(releaseDateStr);
	        } catch (Exception e) {
	            // Handle invalid date format if necessary
	            return LocalDate.now(); // Default to current date if parsing fails
	        }
	    }



	 public List<Movie> getMovies() throws Exception {
	        try {
	            String response= webClient.get()
	                    .uri(uriBuilder -> uriBuilder
	                            .path("/trending/movie/day")
	                            .queryParam("api_key", apiKey)
	                            .build())
	                    .retrieve()
	                    .bodyToMono(String.class)
	                    .block(); // Blocking for simplicity (avoid in reactive applications)
	            
	            JsonNode rootNode=objectMapper.readTree(response);
	            JsonNode moviesNode=rootNode.path("results");
	            
	            List<Movie> movies = new ArrayList<>();
	             
	            for(JsonNode movieNode:moviesNode) {
	            	Movie movie = new Movie();
	            	movie.setMovieId(movieNode.path("id").asInt());
	            	movie.setTitle(movieNode.path("title").asText());
	            	movie.setDescription(movieNode.path("overview").asText());
	            	 movie.setImageUrl("https://image.tmdb.org/t/p/w500" + movieNode.path("poster_path").asText());
	                 movie.setReleaseDate(parseReleaseDate(movieNode.path("release_date").asText()));
	                 movie.setDuration(120);  // Placeholder for duration; adjust as needed
	                 movie.setGenre("Unknown");  // Placeholder for genre; you can expand this
	                 movie.setVideoUrl("https://www.youtube.com/watch?v=dQw4w9WgXcQ"); // Placeholder for video URL

	            	
	                 movies.add(movie);
	            }

	            // Save the movies to the database
	            return movies;
	           


	            
	        } catch (WebClientResponseException e) {
	            // Handle HTTP errors
	            System.err.println("Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
	            throw e;
	        } catch (Exception e) {
	            // Handle other errors
	            System.err.println("Unexpected error: " + e.getMessage());
	            throw e;
	        }
	    }
	 
	 public Movie getMovie(int id) throws Exception {
		    try {
		        // Send request to the external TMDB API to get a single movie by ID
		        String response = webClient.get()
		                .uri(uriBuilder -> uriBuilder
		                        .path("/movie/{id}")
		                        .queryParam("api_key", apiKey)
		                        .build(id))
		                .retrieve()
		                .bodyToMono(String.class)
		                .block(); // Blocking for simplicity (avoid in reactive applications)

		        // If the response is empty or null, handle it accordingly
		        if (response == null || response.isEmpty()) {
		            throw new Exception("No data received from the movie API.");
		        }

		        // Parse the response using ObjectMapper
		        JsonNode rootNode = objectMapper.readTree(response);

		        // Create a movie object and populate its details
		        Movie movie = new Movie();
		        movie.setMovieId(rootNode.path("id").asInt());
		        movie.setTitle(rootNode.path("title").asText());
		        movie.setDescription(rootNode.path("overview").asText());
		        movie.setImageUrl("https://image.tmdb.org/t/p/w500" + rootNode.path("poster_path").asText());
		        movie.setReleaseDate(parseReleaseDate(rootNode.path("release_date").asText()));
		        movie.setDuration(120);  // Placeholder for duration; adjust as needed
		        movie.setGenre("Unknown");  // Placeholder for genre; you can expand this
		        movie.setVideoUrl("https://www.youtube.com/watch?v=dQw4w9WgXcQ"); // Placeholder for video URL

		        // Return the populated movie object
		        return movie;

		    } catch (WebClientResponseException e) {
		        // Handle HTTP errors from the API
		        System.err.println("Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString());
		        throw new Exception("Error fetching movie data: " + e.getMessage());
		    } catch (Exception e) {
		        // Handle other types of errors (e.g., parsing errors)
		        System.err.println("Unexpected error: " + e.getMessage());
		        throw new Exception("Unexpected error occurred: " + e.getMessage());
		    }
		}

}

