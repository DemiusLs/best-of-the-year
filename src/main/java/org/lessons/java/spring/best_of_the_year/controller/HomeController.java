package org.lessons.java.spring.best_of_the_year.controller;

import java.util.ArrayList;

import org.lessons.java.spring.best_of_the_year.model.Movie;
import org.lessons.java.spring.best_of_the_year.model.Song;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {
    
    @GetMapping("/")
    public String Home(Model model ){
        model.addAttribute("user", "Damiano");
        return "home";
    }
    
    
    @GetMapping("/movies")
    public String Movies(Model model){
        model.addAttribute("movieList", getBestMovies());
        return  "movies";
    }

    @GetMapping("/movies/{id}")
    public String SingleMovie(Model model,@PathVariable("id") int movieId){
        ArrayList<Movie> movieList = getBestMovies();
        
        for (Movie movie : movieList) {
            if(movie.getId() == movieId){
                model.addAttribute("movie" , movie);
            }
        }
        return "singleMovie";
    }

    @GetMapping("/songs")
    public String Songs(Model model){ 
        model.addAttribute("songList", getBestSongs());
        return  "songs";
    }
    @GetMapping("/songs/{id}")
    public String SingleSong(Model model,@PathVariable("id") int songId){
        ArrayList<Song> sognList = getBestSongs();
        
        for (Song song : sognList) {
            if(song.getId() == songId){
                model.addAttribute("song" , song);
            }
        }
        return "singleSong";
    }


    private ArrayList<Movie>  getBestMovies(){

        ArrayList<Movie> movieList = new ArrayList<>();
        movieList.add(new Movie(1, "Inception"));
        movieList.add(new Movie(2, "Interstellar"));
        movieList.add(new Movie(3, "The Matrix"));
        return  movieList;

        // return Arrays.asList(
        //     new Movie(1, "Inception"),
        //     new Movie(2, "Interstellar"),
        //     new Movie(3, "The Matrix")
        // );
    }

    private ArrayList<Song>  getBestSongs(){

        ArrayList<Song> SongList = new ArrayList<>();
        SongList.add(new Song(1, "Wind"));
        SongList.add(new Song(2, "Imagine"));
        SongList.add(new Song(3, "Snow"));
        return  SongList;

        //      return List.of(
        //     new Song(1, "Inception"),
        //     new Song(2, "Interstellar"),
        //     new Song(3, "The Matrix")
        // );
    }


}
