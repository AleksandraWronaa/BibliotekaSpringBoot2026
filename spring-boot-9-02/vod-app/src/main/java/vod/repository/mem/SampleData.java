package vod.repository.mem;

import vod.model.Library;
import vod.model.Author;
import vod.model.Book;

import java.util.ArrayList;
import java.util.List;

public class SampleData {
    public static List<Library> libraries = new ArrayList<>();
    public static List<Author> authors = new ArrayList<>();
    public static List<Book> books = new ArrayList<>();

    static {
        Author mickiewicz = new Author(1, "Adam", "Mickiewicz");
        Author sapkowski = new Author(2, "Andrzej", "Sapkowski");

        Book panTadeusz = new Book(1, "Pan Tadeusz", mickiewicz, 5.0f);
        Book wiedźmin = new Book(2, "Ostatnie Zyczenie", sapkowski, 4.8f);

        Library narodowa = new Library(1, "Biblioteka Narodowa", "Warszawa");
        Library jagiellonska = new Library(2, "Biblioteka Jagiellonska", "Krakow");

        bind(narodowa, panTadeusz);
        bind(narodowa, wiedźmin);
        bind(jagiellonska, wiedźmin);

        authors.add(mickiewicz);
        authors.add(sapkowski);
        books.add(panTadeusz);
        books.add(wiedźmin);
        libraries.add(narodowa);
        libraries.add(jagiellonska);
    }

    private static void bind(Library l, Book b) {
        l.addBook(b);
        b.addLibrary(l);
    }
}