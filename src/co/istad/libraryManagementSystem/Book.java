package co.istad.libraryManagementSystem;

import javax.swing.*;
import java.time.LocalDate;

public class Book {
    private String title;
    private String author;
    private String genre;
    private LocalDate publishDate;

    public Book() {}

    public Book(String title, String author, String genre, LocalDate publishDate) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.publishDate = publishDate;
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

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }
}




