package co.istad.libraryManagementSystem;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookDatabase {
    private List<Book> books;

    public BookDatabase() {
        books = new ArrayList<>();

        Book b1 = new Book();
        b1.setTitle("Book title1");
        b1.setAuthor("Koko");
        b1.setGenre("Comic");
        b1.setPublishDate(LocalDate.of(2016, 6,12));

        Book b2 = new Book();
        b2.setTitle("Book title2");
        b2.setAuthor("jame");
        b2.setGenre("Comic");
        b2.setPublishDate(LocalDate.of(2016, 6,12));

        Book b3 = new Book();
        b3.setTitle("Book title3");
        b3.setAuthor("John");
        b3.setGenre("Comic");
        b3.setPublishDate(LocalDate.of(2016, 6,12));

        books.add(b1);
        books.add(b2);
        books.add(b3);

    }

    public List<Book> getBooks() {
        return books;
    }
}
