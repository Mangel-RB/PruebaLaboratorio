import java.time.LocalDate;

/**
 * @author manana
 **/
public class Movie {
    private String title, dir;

    private Genre genre;
    private int duration;
    private LocalDate premiere;
    private double ranking;

    public Movie(String title, String dir, Genre genre, int duration, LocalDate premiere, double ranking) {
        this.title = title;
        this.dir = dir;
        this.genre = genre;
        this.duration = duration;
        this.premiere = premiere;
        this.ranking = ranking;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + title + '\'' +
                ", author='" + dir + '\'' +
                ", genre=" + genre +
                ", duration=" + duration +
                ", premiere=" + premiere +
                ", ranking=" + ranking +
                '}';
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        this.dir = dir;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public LocalDate getPremiere() {
        return premiere;
    }

    public void setPremiere(LocalDate premiere) {
        this.premiere = premiere;
    }

    public double getRanking() {
        return ranking;
    }

    public void setRanking(double ranking) {
        this.ranking = ranking;
    }
}
