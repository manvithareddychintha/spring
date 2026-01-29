package com.example.springbootdemo.repository;

import com.example.springbootdemo.models.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtistJpaRepository extends JpaRepository<Artist,Long> {
}
