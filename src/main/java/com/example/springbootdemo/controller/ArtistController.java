package com.example.springbootdemo.controller;

import com.example.springbootdemo.models.Artist;
import com.example.springbootdemo.repository.ArtistJpaRepository;
import com.example.springbootdemo.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ArtistController {
    @Autowired
    public ArtistJpaRepository artistRepository;

    @GetMapping("/artists")
    public List<Artist> findAll(){
        return artistRepository.findAll();
    }

    @GetMapping("/artists/{id}")
    public ResponseEntity getOne(@PathVariable Long id){
        return artistRepository.findById(id).map(a -> ResponseEntity.ok(a)).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/artists/{id}")
    public ResponseEntity del(@PathVariable Long id){
         if (artistRepository.existsById(id)){
             artistRepository.deleteById(id);
             return ResponseEntity.noContent().build();
         }
         return ResponseEntity.notFound().build();
    }

    @PostMapping("/artists")
    public ResponseEntity create(@RequestBody Artist artist){
        artistRepository.save(artist);
        return ResponseEntity.status(HttpStatus.CREATED).body(artist);
    }

    @PutMapping("/artists/{id}")
    public ResponseEntity update(@PathVariable Long id,@RequestBody Artist artist){
        if(!artistRepository.existsById(id))
            return ResponseEntity.notFound().build();
        artist.setId(id);
        artistRepository.save(artist);
        return ResponseEntity.ok(artist);
    }
}
