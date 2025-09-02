package com.amazon.model;

import jakarta.persistence.Entity;

import java.sql.Date;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="movies")
	public class Movie {
	    @Id
	    
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private int movieId;

	    private String title;
	    @Column(length=1000)
	    private String description;
	    private String imageUrl;
	    private LocalDate releaseDate;
	    private int duration;
	    private String genre;
	    private String videoUrl;
	    
	    
	    
		public int getMovieId() {
			return movieId;
		}
		public void setMovieId(int movieId) {
			this.movieId = movieId;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getDescription() {
			return description;
		}
		public void setDescription(String description) {
			this.description = description;
		}
		public String getImageUrl() {
			return imageUrl;
		}
		public void setImageUrl(String imageUrl) {
			this.imageUrl = imageUrl;
		}
		public LocalDate getReleaseDate() {
			return releaseDate;
		}
		public void setReleaseDate(LocalDate releaseDate) {
			this.releaseDate = releaseDate;
		}
		public int getDuration() {
			return duration;
		}
		public void setDuration(int duration) {
			this.duration = duration;
		}
		public String getGenre() {
			return genre;
		}
		public void setGenre(String genre) {
			this.genre = genre;
		}
		public String getVideoUrl() {
			return videoUrl;
		}
		public void setVideoUrl(String videoUrl) {
			this.videoUrl = videoUrl;
		}

	    
	    
	    // Getters and setters
	}



