package com.lulu.song;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/lulu/songs")
public class SongController {

    @Autowired
    private SongRepository songRepository;

    // GET all songs
    @GetMapping
    public List<Song> getAllSongs() {
        return songRepository.findAll();
    }

    // POST add new song
    @PostMapping
    public Song addSong(@RequestBody Song song) {
        return songRepository.save(song);
    }

    // GET song by id
    @GetMapping("/{id}")
    public Song getSongById(@PathVariable Long id) {
        Optional<Song> song = songRepository.findById(id);
        return song.orElse(null);
    }

    // DELETE song
    @DeleteMapping("/{id}")
    public String deleteSong(@PathVariable Long id) {
        songRepository.deleteById(id);
        return "Song with ID " + id + " deleted.";
    }

    // UPDATE song
    @PutMapping("/{id}")
    public Song updateSong(@PathVariable Long id, @RequestBody Song newSong) {

        Optional<Song> optionalSong = songRepository.findById(id);

        if (optionalSong.isPresent()) {

            Song song = optionalSong.get();

            song.setTitle(newSong.getTitle());
            song.setArtist(newSong.getArtist());
            song.setAlbum(newSong.getAlbum());
            song.setGenre(newSong.getGenre());
            song.setUrl(newSong.getUrl());

            return songRepository.save(song);
        }

        return null;
    }

    // SEARCH songs
    @GetMapping("/search/{term}")
    public List<Song> searchSongs(@PathVariable String term) {

        String keyword = term.toLowerCase();

        return songRepository.findAll().stream()
                .filter(song ->
                        song.getTitle().toLowerCase().contains(keyword) ||
                                song.getArtist().toLowerCase().contains(keyword) ||
                                song.getAlbum().toLowerCase().contains(keyword) ||
                                song.getGenre().toLowerCase().contains(keyword) ||
                                song.getUrl().toLowerCase().contains(keyword)
                )
                .collect(Collectors.toList());
    }
}