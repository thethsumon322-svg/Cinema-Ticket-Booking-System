package cinema.dao;

import java.util.ArrayList;
import cinema.model.Genre;

public class GenreDAO {

    private ArrayList<Genre> genres = new ArrayList<>();

    public void addGenre(Genre genre) {
        genres.add(genre);
    }

    public ArrayList<Genre> viewGenres() {
        return genres;
    }

    public Genre findGenreById(int genreId) {
        for (Genre genre : genres) {
            if (genre.getGenreId() == genreId) {
                return genre;
            }
        }
        return null;
    }
}