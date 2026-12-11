package cinema.dao;

import java.util.ArrayList;
import cinema.model.Movie;

public class MovieDAO {

    private ArrayList<Movie> movies = new ArrayList<>();

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public ArrayList<Movie> viewMovies() {
        return movies;
    }

    public boolean updateMovie(Movie updatedMovie) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getMovieId() == updatedMovie.getMovieId()) {
                movies.set(i, updatedMovie);
                return true;
            }
        }
        return false;
    }

    public boolean deleteMovie(int movieId) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getMovieId() == movieId) {
                movies.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Movie> searchMovie(String keyword) {
        ArrayList<Movie> results = new ArrayList<>();

        for (Movie movie : movies) {
            if (movie.getTitle().toLowerCase()
                    .contains(keyword.toLowerCase())) {
                results.add(movie);
            }
        }

        return results;
    }

    public Movie findMovieById(int movieId) {
        for (Movie movie : movies) {
            if (movie.getMovieId() == movieId) {
                return movie;
            }
        }
        return null;
    }
}