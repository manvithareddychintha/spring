package com.example.springbootdemo.controller;

import com.example.springbootdemo.models.Album;
import com.example.springbootdemo.models.Artist;
import com.example.springbootdemo.repository.AlbumJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AlbumController {
    @Autowired
    public AlbumJpaRepository albumRepository;

    @GetMapping("/album")
    public List<Album> findAll(){
        return albumRepository.findAll();
    }

    @GetMapping("/album/{id}")
    public ResponseEntity getOne(@PathVariable Long id){
        return albumRepository.findById(id).map(a -> ResponseEntity.ok(a)).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/album/{id}")
    public ResponseEntity del(@PathVariable Long id){
        if (albumRepository.existsById(id)){
            albumRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/album")
    public ResponseEntity create(@RequestBody Album album){
        albumRepository.save(album);
        return ResponseEntity.status(HttpStatus.CREATED).body(album);
    }

    @PutMapping("/album/{id}")
    public ResponseEntity update(@PathVariable Long id,@RequestBody Album album){
        if(!albumRepository.existsById(id))
            return ResponseEntity.notFound().build();
        album.setId(id);
        albumRepository.save(album);
        return ResponseEntity.ok(album);
    }
}
