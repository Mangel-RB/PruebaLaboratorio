import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @autor manana
 **/
public class Main {
    static List<Movie> library;
    static List<Book> booksLibrary;
    static Set<Book> bookSet = new TreeSet<>();

    final class Prueba /*extends Main*/{ //Se puede hacer el extends Main, pero en este caso no es necesario

    }

    static class PruebaEstatica{
        static Set<Book> bookSet = new TreeSet<>();
        void m(){
            //bookSet

            final int n = 0;

            class Anidada{
                {
                    System.out.println(n); // Solo se le pueden pasar valores final o effectively final, de clases superiores, a esta clase.
                }
            }
        }
    }


    static void main(String[] args) {

        //region PruebaEstatica
//        Main.Prueba obj1 = new Main().new Prueba();
//        Main.PruebaEstatica obj4 = new Main.PruebaEstatica();
//        Main obj2 = new Main();
//        Main.Prueba obj3 = obj2.new Prueba();
//endregion

// Prueba gato
// region PruebaGato
//        Gato miGato = new Gato("Pepe",13);
//        Gato otroGato = new Gato("Juan",4);
//        miGato.miau(); //Siempre emite lo mismo, no se puede iterar
//        /*miGato.maullar(new EmitirSonido() {
//            @Override
//            public void miau() {
//                System.out.println("guau - " + miGato.age);
//            }
//        });
//        // En estas dos de maullar puedes variar qué quieres que te muestre, usando clases anónimas
//        otroGato.maullar(new EmitirSonido() {
//            @Override
//            public void miau() {
//                System.out.println("Rrrrr - " + otroGato.name);
//            }
//        });*/
//
//        // Aquí hacemos "lo mismo" que arriba usando una expresión lambda
//        otroGato.maullar((n, c) -> "Miau - " + n + c); // return de forma implícita
        // endregion

//        booksLibrary.forEach(System.out::println);
//        booksLibrary.stream()
//                    .limit(10)
//                    .forEach(book -> System.out.println(book.getTitle()));
//        Book b1 = new Book("Java SE 21", "Ricardo Nava (el mejor)", GenreBook.DIDACTIC, LocalDate.of(2022, 4, 18), 10);

//        serializeBook("C:\\Users\\manana\\Documents\\Prueba\\book.ser", b1);
//        System.out.println(deserializeBook("C:\\Users\\manana\\Documents\\Prueba\\book.ser"));

/*
        Book b2 = new Book("Java SE 21", "Migla", GenreBook.DIDACTIC, 80, LocalDate.of(2022, 4, 18), 10);
        Book b3 = new Book("Java SE 21", "Migla", GenreBook.DIDACTIC, 80, LocalDate.of(2023, 4, 18), 10);
        Book b4 = new Book("Java SE 21", "Migla", GenreBook.DIDACTIC, 120, LocalDate.of(2023, 4, 18), 10);

        booksLibrary.sort(new Comparator<Book>() {
            @Override
            public int compare(Book o1, Book o2) {
                return (int) (o2.getRanking() * 10) - (int) (o1.getRanking() * 10);
            }
        });
        booksLibrary.forEach(book -> System.out.println(book));

        List<Book> booksLibrary2 = new ArrayList<>();

        System.out.println(bookSet.add(b1));
        System.out.println(bookSet.add(b2));
        System.out.println(bookSet.add(b3));


        booksLibrary2.addAll(bookSet);
        booksLibrary2.add(b4);

        Collections.sort(booksLibrary2);

        booksLibrary2.sort(Comparator.comparing((Book b) -> b.getPages()).reversed()); // Sort books by pages, from the biggest to the smallest number of pages

        booksLibrary2.forEach(book -> System.out.println(book.toString()));

        for(Book book: booksLibrary){ // Da exception (.ConcurrentModificationException)
            if(book.getTitle().equals("Java SE 21"))
                booksLibrary.remove(book);
        }

        Iterator<Book> it = booksLibrary.iterator();

        while (it.hasNext()){
            Book b = it.next();
            if(b.getTitle().equals("Java SE 21")) {
                it.remove();
                break;
            }
        }
*/
//        System.out.println("\n" + booksLibrary.get(0)); // Hemos eliminado los libros con el titulo más arriba

//    }
//region static
//    static {
////        Movie m1 = new Movie("LOTR1", "Peter Jackson", Genre.FANTASY, 178, LocalDate.of(2001,
////                12, 10), 9.5);
////        Movie m2 = new Movie("LOTR2", "Peter Jackson", Genre.FANTASY, 179, LocalDate.of(2002,
////                12, 5), 9.8);
////        Movie m3 = new Movie("LOTR3", "Peter Jackson", Genre.FANTASY, 201, LocalDate.of(2003,
////                12, 1), 10);
////        Movie m4 = new Movie("Annihilation", "Alex Garland", Genre.SCIFI, 115, LocalDate.of(2018,
////                2, 13), 9.5);
////        Movie m5 = new Movie("John Carpenter's The Thing", "John Carpenter", Genre.HORROR, 109, LocalDate.of(1982,
////                6, 25), 10);
////        Movie m6 = new Movie("Jurassic Park", "Steven Spielberg", Genre.FANTASY, 127, LocalDate.of(1993,
////                6, 9), 9);
////        Movie m7 = new Movie("DUNE: 1", "Denis Villeneuve", Genre.SCIFI, 155, LocalDate.of(2021,
////                9, 3), 10);
////        Movie m8 = new Movie("DUNE: 2", "Denis Villeneuve", Genre.SCIFI, 166, LocalDate.of(2024,
////                2, 15), 10);
////        Movie m9 = new Movie("Birds of Prey", "Cathy Yan", Genre.ACTION, 109, LocalDate.of(2020,
////                1, 29), 0);
////        Movie m10 = new Movie("The Drama", "Kristoffer Borgli", Genre.COMEDY, 105, LocalDate.of(2026,
////                3, 17), 8);
////        Movie m11 = new Movie("Other Mommy", "Rob Savage", Genre.HORROR, 93, LocalDate.of(2026,
////                10, 8), 2);
////        Movie m12 = new Movie("1917", "Sam Mendes", Genre.DRAMA, 119, LocalDate.of(2019,
////                12, 4), 9.7);

//
//        bookSet.addAll(Set.of(b1, b2, b3, b4, b5, b6, b7, b8, b9, b10));
//endregion
        //myWriter("Rojo","Azul","Verde","Amarillo");

//        myWriter("C:\\Users\\manana\\Documents\\Pruebas\\Test\\.Colores.txt", "a");

//        System.out.println(myReader("C:\\Users\\manana\\Documents\\Prueba\\Colores.txt"));

        System.out.println(Arrays.toString(booksLibrary.getFirst().toString().split("Book")));

        Path p = Path.of("C:\\Users\\manana\\Documents\\Pruebas\\Test\\books.csv");

        if(outputBooks(booksLibrary, p)){
            inputBooks(p).forEach(System.out::println);
        }

    }

    public static String myReader(String file){
        StringBuilder sb = new StringBuilder();

        try(FileReader fw = new FileReader(file);
            BufferedReader bw = new BufferedReader(fw)){
            String line = "";
            while ((line = bw.readLine()) != null){
                sb.append(line + "\n");
            }

        } catch (IOException e) {
            System.err.println("Se ha producido un error IO");
            e.printStackTrace();
        }
        return sb.toString();
    }

    public static void myWriter(String file, String... colores){
        myWriter(false, file, colores);
    }

    public static void myWriter(boolean mode, String file, String... colores){

        File realFile = new File(file);

        if(realFile.exists()){
            try(FileWriter fw = new FileWriter(file, mode);
                BufferedWriter bw = new BufferedWriter(fw)){

                String txt = Arrays.stream(colores)
                        .parallel()
                        .collect(Collectors.joining("\n"));
                if(realFile.isHidden()){
                    bw.write(txt);
                    realFile.setReadOnly();
                }
            } catch (IOException ex) {
                System.err.println(ex);
            }
        }else{
            System.out.println("La ruta que esta facilitando no existe. \n Procedo a crearlo...");
            realFile.getParentFile().mkdirs();
            try {
                realFile.createNewFile();
                Files.setAttribute(realFile.toPath(), "dos:hidden", true);
            } catch (IOException e) {
                System.err.println("Hola");
            }
            myWriter(true, file, colores);
        }
    }

    public static void serializeBook(String filePath, Book book){
        try(FileOutputStream fos = new FileOutputStream(filePath);
            ObjectOutputStream oos = new ObjectOutputStream(fos))
        {
            oos.writeObject(book);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Book deserializeBook(String filePath){

        Book book = null;

        try(FileInputStream fis = new FileInputStream(filePath);
            ObjectInputStream ois = new ObjectInputStream(fis))
        {
            book = (Book) ois.readObject();
        }
        catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return book;
    }

    public static boolean outputBooks(List<Book> books, Path p){
        StandardOpenOption option = (p.toFile().exists()) ? StandardOpenOption.APPEND : StandardOpenOption.CREATE;

        try {
            Files.write(p, books.stream().map(b->b.getCSV()).toList(), StandardCharsets.UTF_8, option);
        } catch (IOException e) {
            System.err.println(e);
            return false;
        }
        return true;
    }

    public static List<Book> inputBooks(Path p){

        String fileName = p.getFileName().toString();
        List<Book> miLista = new ArrayList<>();

        if(fileName.substring(fileName.lastIndexOf('.')).equals(".csv")){
            try {
                miLista = Files.lines(p,StandardCharsets.UTF_8)
                               .map(b -> b.split(";"))
                               .map(a -> new Book(a[0]
                                                        ,a[1]
                                                        ,GenreBook.valueOf(a[2])
                                                        ,Integer.parseInt(a[3])
                                                        ,LocalDate.parse(a[4])
                                                        ,Double.parseDouble(a[5])))
                               .collect(Collectors.toList());
            } catch (IOException e) {
                System.err.println(e);
            }
        }else System.err.println("a");
        return miLista;
    }


    static{

        Book b1 = new Book("Java SE 21", "Ricardo Nava (el mejor)", GenreBook.DIDACTIC, 80, LocalDate.of(2022, 4, 18), 10);
        Book b2 = new Book("LOTR (Comunidad del anillo)", "JRR Tolkien", GenreBook.FANTASY, 423, LocalDate.of(1954, 7, 29), 9);
        Book b3 = new Book("LOTR (Las Dos Torres)", "JRR Tolkien", GenreBook.FANTASY, 352, LocalDate.of(1954, 11,11), 8);
        Book b4 = new Book("1984", "George Orwell", GenreBook.FICTION, 326, LocalDate.of(1950, 1, 21), 10);
        Book b5 = new Book("Un mundo Feliz", "Aldous Huxley", GenreBook.FICTION, 311, LocalDate.of(1932, 2, 4), 4);
        Book b6 = new Book("El Arte de Gobernar", "Mariano Rajoy", GenreBook.POLITICAL, 128, LocalDate.of(2025, 6, 28), 10);
        Book b7 = new Book("El Principe", "Nicolas Maquiavelo", GenreBook.POLITICAL, 192, LocalDate.of(1532, 1, 1), 10);
        Book b8 = new Book("Rayuela", "Julio Cortazar", GenreBook.ROMANCE, 733, LocalDate.of(1963, 6, 28), 7);
        // =======================================
// FANTASY (8 libros)
// =======================================

        Book b9 = new Book("El Hobbit", "J.R.R. Tolkien", GenreBook.FANTASY, 310, LocalDate.of(1937, 9, 21), 9.8);

        Book b10 = new Book("Harry Potter y la piedra filosofal", "J.K. Rowling", GenreBook.FANTASY, 223, LocalDate.of(1997, 6, 26), 9.5);

        Book b11 = new Book("Harry Potter y la cámara secreta", "J.K. Rowling", GenreBook.FANTASY, 251, LocalDate.of(1998, 7, 2), 8.4);

        Book b12 = new Book("Harry Potter y el prisionero de Azkaban", "J.K. Rowling", GenreBook.FANTASY, 317, LocalDate.of(1999, 7, 8), 9.3);

        Book b13 = new Book("El Silmarillion", "J.R.R. Tolkien", GenreBook.FANTASY, 365, LocalDate.of(1977, 9, 15), 7.2);

        Book b14 = new Book("Juego de tronos", "George R.R. Martin", GenreBook.FANTASY, 694, LocalDate.of(1996, 9, 1), 9.7);

        Book b15 = new Book("El nombre del viento", "Patrick Rothfuss", GenreBook.FANTASY, 662, LocalDate.of(2007, 3, 27), 8.9);

        Book b16 = new Book("El león, la bruja y el armario", "C.S. Lewis", GenreBook.FANTASY, 172, LocalDate.of(1950, 10, 16), 6.3);


// =======================================
// MYSTERY (8 libros)
// =======================================

        Book b17 = new Book("El código Da Vinci", "Dan Brown", GenreBook.MYSTERY, 464, LocalDate.of(2003, 3, 18), 8.6);

        Book b18 = new Book("Perdida", "Gillian Flynn", GenreBook.MYSTERY, 419, LocalDate.of(2012, 6, 5), 7.8);

        Book b19 = new Book("La paciente silenciosa", "Alex Michaelides", GenreBook.MYSTERY, 336, LocalDate.of(2019, 2, 5), 9.1);

        Book b20 = new Book("El club del crimen de los jueves", "Richard Osman", GenreBook.MYSTERY, 400, LocalDate.of(2020, 9, 3), 6.9);

        Book b21 = new Book("La chica del tren", "Paula Hawkins", GenreBook.MYSTERY, 336, LocalDate.of(2015, 1, 13), 4.3);

        Book b22 = new Book("La lista de invitados", "Lucy Foley", GenreBook.MYSTERY, 384, LocalDate.of(2020, 2, 20), 7.4);

        Book b23 = new Book("Y no quedó ninguno", "Agatha Christie", GenreBook.MYSTERY, 272, LocalDate.of(1939, 11, 6), 9.6);

        Book b24 = new Book("La mujer en la ventana", "A.J. Finn", GenreBook.MYSTERY, 427, LocalDate.of(2018, 1, 2), 3.7);


// =======================================
// COMEDY (7 libros)
// =======================================

        Book b25 = new Book("Guía del autoestopista galáctico", "Douglas Adams", GenreBook.COMEDY, 208, LocalDate.of(1979, 10, 12), 9.4);

        Book b26 = new Book("Buenos presagios", "Terry Pratchett y Neil Gaiman", GenreBook.COMEDY, 288, LocalDate.of(1990, 5, 10), 8.2);

        Book b27 = new Book("El diario de Bridget Jones", "Helen Fielding", GenreBook.COMEDY, 310, LocalDate.of(1996, 1, 1), 5.6); // Fecha convencional

        Book b28 = new Book("La conjura de los necios", "John Kennedy Toole", GenreBook.COMEDY, 338, LocalDate.of(1980, 1, 1), 9.9); // Fecha convencional

        Book b29 = new Book("Diario de Greg", "Jeff Kinney", GenreBook.COMEDY, 221, LocalDate.of(2007, 4, 1), 7.1);

        Book b30 = new Book("El abuelo que saltó por la ventana y se largó", "Jonas Jonasson", GenreBook.COMEDY, 391, LocalDate.of(2009, 9, 9), 6.5);

        Book b31 = new Book("El proyecto esposa", "Graeme Simsion", GenreBook.COMEDY, 295, LocalDate.of(2013, 1, 1), 4.8); // Fecha convencional


// =======================================
// ROMANCE (7 libros)
// =======================================

        Book b32 = new Book("Orgullo y prejuicio", "Jane Austen", GenreBook.ROMANCE, 432, LocalDate.of(1813, 1, 28), 9.2);

        Book b33 = new Book("Jane Eyre", "Charlotte Brontë", GenreBook.ROMANCE, 532, LocalDate.of(1847, 10, 16), 8.7);

        Book b34 = new Book("Bajo la misma estrella", "John Green", GenreBook.ROMANCE, 313, LocalDate.of(2012, 1, 10), 7.9);

        Book b35 = new Book("Yo antes de ti", "Jojo Moyes", GenreBook.ROMANCE, 480, LocalDate.of(2012, 1, 5), 6.8);

        Book b36 = new Book("El cuaderno de Noah", "Nicholas Sparks", GenreBook.ROMANCE, 214, LocalDate.of(1996, 10, 1), 3.4);

        Book b37 = new Book("Romper el círculo", "Colleen Hoover", GenreBook.ROMANCE, 367, LocalDate.of(2016, 8, 2), 5.9);

        Book b38 = new Book("La hipótesis del amor", "Ali Hazelwood", GenreBook.ROMANCE, 400, LocalDate.of(2021, 9, 14), 8.1);


//// =======================================
//// FICTION (8 libros)
//// =======================================

        Book b39 = new Book("El gran Gatsby", "F. Scott Fitzgerald", GenreBook.FICTION, 218, LocalDate.of(1925, 4, 10), 9.6);

        Book b40 = new Book("Matar a un ruiseñor", "Harper Lee", GenreBook.FICTION, 281, LocalDate.of(1960, 7, 11), 9.8);

        Book b41 = new Book("El guardián entre el centeno", "J.D. Salinger", GenreBook.FICTION, 277, LocalDate.of(1951, 7, 16), 5.2);

        Book b42 = new Book("Rebelión en la granja", "George Orwell", GenreBook.FICTION, 112, LocalDate.of(1945, 8, 17), 8.8);

        Book b43 = new Book("Fahrenheit 451", "Ray Bradbury", GenreBook.FICTION, 158, LocalDate.of(1953, 10, 19), 9.3);

        Book b44 = new Book("La carretera", "Cormac McCarthy", GenreBook.FICTION, 287, LocalDate.of(2006, 9, 26), 2.6);

        Book b45 = new Book("Los juegos del hambre", "Suzanne Collins", GenreBook.FICTION, 374, LocalDate.of(2008, 9, 14), 7.7);

        Book b46 = new Book("El cuento de la criada", "Margaret Atwood", GenreBook.FICTION, 311, LocalDate.of(1985, 1, 1), 4.1); // Fecha convencional


//// =======================================
//// POLITICAL (7 libros)
//// =======================================

        Book b47 = new Book("Manifiesto del Partido Comunista", "Karl Marx y Friedrich Engels", GenreBook.POLITICAL, 23, LocalDate.of(1848, 2, 1), 3.2); // Día convencional; publicado a finales de febrero

        Book b48 = new Book("La democracia en América", "Alexis de Tocqueville", GenreBook.POLITICAL, 812, LocalDate.of(1835, 1, 1), 8.5); // Fecha convencional; primer volumen de 1835

        Book b49 = new Book("Sobre la libertad", "John Stuart Mill", GenreBook.POLITICAL, 207, LocalDate.of(1859, 1, 1), 9.0); // Fecha convencional

        Book b50 = new Book("Camino de servidumbre", "Friedrich Hayek", GenreBook.POLITICAL, 266, LocalDate.of(1944, 1, 1), 6.4); // Fecha convencional

        Book b51 = new Book("Los orígenes del totalitarismo", "Hannah Arendt", GenreBook.POLITICAL, 477, LocalDate.of(1951, 1, 1), 9.5); // Fecha convencional

        Book b52 = new Book("El fin de la historia y el último hombre", "Francis Fukuyama", GenreBook.POLITICAL, 418, LocalDate.of(1992, 1, 1), 2.8); // Fecha convencional

        Book b53 = new Book("El choque de civilizaciones", "Samuel P. Huntington", GenreBook.POLITICAL, 367, LocalDate.of(1996, 1, 1), 7.3); // Fecha convencional


//// =======================================
//// DIDACTIC (7 libros)
//// =======================================

        Book b54 = new Book("Código limpio", "Robert C. Martin", GenreBook.DIDACTIC, 464, LocalDate.of(2008, 8, 1), 9.9); // Día convencional

        Book b55 = new Book("Effective Java (3rd Edition)", "Joshua Bloch", GenreBook.DIDACTIC, 416, LocalDate.of(2017, 12, 18), 9.7);

        Book b56 = new Book("Java Concurrency in Practice", "Brian Goetz y otros", GenreBook.DIDACTIC, 432, LocalDate.of(2006, 5, 1), 8.6); // Día convencional

        Book b57 = new Book("Head First Java (3rd Edition)", "Kathy Sierra, Bert Bates y Trisha Gee", GenreBook.DIDACTIC, 754, LocalDate.of(2022, 5, 1), 6.7); // Día convencional

        Book b58 = new Book("Design Patterns", "Erich Gamma, Richard Helm, Ralph Johnson y John Vlissides", GenreBook.DIDACTIC, 416, LocalDate.of(1994, 10, 1), 9.4); // Día convencional

        Book b59 = new Book("The Pragmatic Programmer", "Andrew Hunt y David Thomas", GenreBook.DIDACTIC, 352, LocalDate.of(1999, 10, 20), 8.3);

        Book b60 = new Book("Refactoring (2nd Edition)", "Martin Fowler", GenreBook.DIDACTIC, 448, LocalDate.of(2018, 11, 20), 9.1);

        booksLibrary = new ArrayList<>( List.of(
                b1, b2, b3, b4, b5, b6, b7, b8, b9, b10,
                b11, b12, b13, b14, b15, b16, b17, b18, b19, b20,
                b21, b22, b23, b24, b25, b26, b27, b28, b29, b30,
                b31, b32, b33, b34, b35, b36, b37, b38, b39, b40,
                b41, b42, b43, b44, b45, b46, b47, b48, b49, b50,
                b51, b52, b53, b54, b55, b56, b57, b58, b59, b60
        ));
    }
}

