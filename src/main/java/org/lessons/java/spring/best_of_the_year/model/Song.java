package org.lessons.java.spring.best_of_the_year.model;

import java.io.Serializable;

public class Song implements Serializable{
    
    private int id;
    private String titolo;

    public Song(){}
    public Song(int id, String titolo){
        this.id = id;
        this.titolo = titolo;
    }

    public void setId(int id){
         this.id = id;
    }
    public int getId(){
        return id;
    }

    public void setId(String titolo){
         this.titolo = titolo;
    }
    public String getTitolo(){
        return titolo;
    }

    @Override
    public String toString(){
        return  String.format( "Titolo: %s Id: %s", titolo , id);
    }
}