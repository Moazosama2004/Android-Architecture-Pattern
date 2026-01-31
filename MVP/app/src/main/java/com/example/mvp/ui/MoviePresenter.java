package com.example.mvp.ui;

import com.example.mvp.model.MovieModel;

public class MoviePresenter {
    private MovieView view;

    public MoviePresenter(MovieView view) {
        this.view = view;
    }


    private MovieModel getMovieNameFromDataBase(){
        return new MovieModel("none" , "none" , "Avengers: Endgame" , "none");
    }

    public void getMovieName(){
        view.showMovieDetails(getMovieNameFromDataBase().getName());
    }
}
