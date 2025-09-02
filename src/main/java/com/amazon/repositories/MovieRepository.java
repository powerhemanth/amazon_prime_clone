package com.amazon.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.amazon.model.Movie;

public interface MovieRepository extends JpaRepository<Movie,Integer> {

}
