package org.lessons.java.spring.best_of_the_year.controller;

import java.util.ArrayList;

import org.lessons.java.spring.best_of_the_year.model.Movie;
import org.lessons.java.spring.best_of_the_year.model.Song;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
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

    @GetMapping("/songs")
    public String Songs(Model model){ 
        model.addAttribute("songList", getBestSongs());
        return  "songs";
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
        SongList.add(new Song(1, "Inception"));
        SongList.add(new Song(2, "Interstellar"));
        SongList.add(new Song(3, "The Matrix"));
        return  SongList;

        //      return List.of(
        //     new Song(1, "Inception"),
        //     new Song(2, "Interstellar"),
        //     new Song(3, "The Matrix")
        // );
    }


}
