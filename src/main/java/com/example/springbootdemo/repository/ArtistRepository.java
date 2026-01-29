package com.example.springbootdemo.repository;

import com.example.springbootdemo.models.Artist;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ArtistRepository {

    private final List<Artist> artists = new ArrayList<>();
    private Long idCounter = 1L;

    public ArtistRepository() {
        // Sample data
        save(new Artist(null, "Pink Floyd", "British rock band"));
        save(new Artist(null, "The Beatles", "British rock band"));
        save(new Artist(null, "Led Zeppelin", "British rock band"));
    }

    public List<Artist> findAll() {
        return new ArrayList<>(artists);
    }

    public Optional<Artist> findById(Long id) {
        return artists.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    public Artist save(Artist artist) {
        if (artist.getId() == null) {
            artist.setId(idCounter++);
            artists.add(artist);
            return artist;
        }
        return update(artist);
    }

    public Artist update(Artist artist) {
        for (Artist a : artists) {
            if (a.getId().equals(artist.getId())) {
                a.setName(artist.getName());
                a.setDescription(artist.getDescription());
                return a;
            }
        }
        return null;
    }


    public void deleteById(Long id) {
        artists.removeIf(a -> a.getId().equals(id));
    }

    public boolean existsById(Long id) {
        return artists.stream().anyMatch(a -> a.getId().equals(id));
    }
}