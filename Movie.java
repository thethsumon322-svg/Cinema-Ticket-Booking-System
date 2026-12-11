package cinema.model;

public class Movie {

    private int movieId;
    private String title;
    private String director;
    private int releaseYear;
    private Genre genre;

    public Movie(int movieId, String title, String director,
                 int releaseYear, Genre genre) {

        this.movieId = movieId;
        this.title = title;
        this.director = director;
        this.releaseYear = releaseYear;
        this.genre = genre;
    }

    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    
    public String toString() {
        return movieId + " | " + title + " | "
                + director + " | " + releaseYear
                + " | " + genre.getGenreName();
    }
}