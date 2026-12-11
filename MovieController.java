package cinema.controller;

import java.util.ArrayList;

import cinema.dao.GenreDAO;
import cinema.dao.MovieDAO;
import cinema.model.Genre;
import cinema.model.Movie;

public class MovieController {

    private MovieDAO movieDAO;
    private GenreDAO genreDAO;

    public MovieController() {
        movieDAO = new MovieDAO();
        genreDAO = new GenreDAO();
    }

   
    public void addGenre(int genreId, String genreName) {
        Genre genre = new Genre(genreId, genreName);
        genreDAO.addGenre(genre);
    }

    
    public ArrayList<Genre> viewGenres() {
        return genreDAO.viewGenres();
    }

   
    public boolean addMovie(int movieId, String title,
                            String director, int releaseYear,
                            int genreId) {

        Genre genre = genreDAO.findGenreById(genreId);

        if (genre == null) {
            return false;
        }

        Movie movie = new Movie(
                movieId,
                title,
                director,
                releaseYear,
                genre
        );

        movieDAO.addMovie(movie);
        return true;
    }

    
    public ArrayList<Movie> viewMovies() {
        return movieDAO.viewMovies();
    }

    
    public Movie selectMovie(int movieId) {
        return movieDAO.findMovieById(movieId);
    }

    
    public ArrayList<Movie> searchMovie(String keyword) {
        return movieDAO.searchMovie(keyword);
    }

    
    public boolean deleteMovie(int movieId) {
        return movieDAO.deleteMovie(movieId);
    }

  
    public boolean updateMovie(int movieId,
                               String title,
                               String director,
                               int releaseYear,
                               int genreId) {

        Genre genre = genreDAO.findGenreById(genreId);

        if (genre == null) {
            return false;
        }

        Movie movie = new Movie(
                movieId,
                title,
                director,
                releaseYear,
                genre
        );

        return movieDAO.updateMovie(movie);
    }
}