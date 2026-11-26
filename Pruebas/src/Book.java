import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * @author manana
 **/
public class Book implements Comparable<Book>, Serializable{
    private String title, author;

    static final long serialVersionUID = 43L;

    private GenreBook genre;
    private int pages;
    private transient LocalDate publication;
    private double ranking;

    private boolean booleanPrueba;

    public Book(String title, String author, GenreBook genre, int pages, LocalDate publication, double ranking) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.pages = pages;
        this.publication = publication;
        this.ranking = ranking;

        this.booleanPrueba = booleanPrueba;
    }

    public boolean isBooleanPrueba() {
        return booleanPrueba;
    }

    public void setBooleanPrueba(boolean booleanPrueba) {
        this.booleanPrueba = booleanPrueba;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre=" + genre +
                ", pages=" + pages +
                ", publication=" + publication +
                ", ranking=" + ranking +
                '}';
    }

    public String getCSV(){
        return title + ";" + author + ";" + genre + ";" + pages + ";" + publication + ";" + ranking;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object instanceof Book book)
            return Objects.equals(title, book.title) && Objects.equals(author, book.author) && genre == book.genre && Objects.equals(publication, book.publication);
        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, genre, publication);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public GenreBook getGenre() {
        return genre;
    }

    public void setGenre(GenreBook genre) {
        this.genre = genre;
    }

//    public int getPages() {
//        return pages;
//    }
//
//    public void setPages(int pages) {
//        this.pages = pages;
//    }

    public LocalDate getPublication() {
        return publication;
    }

    public void setPublication(LocalDate publication) {
        this.publication = publication;
    }

    public double getRanking() {
        return ranking;
    }

    public void setRanking(double ranking) {
        this.ranking = ranking;
    }

    @Override
    public int compareTo(Book o) {

        return (this.getTitle().compareTo(o.getTitle()) == 0)
                ? (this.getAuthor().compareTo(o.getAuthor()) != 0)
                ? this.getAuthor().compareTo(o.getAuthor())
                : o.getPublication().getYear() - this.getPublication().getYear()
                : o.getTitle().compareTo(this.getTitle());
    }
}
