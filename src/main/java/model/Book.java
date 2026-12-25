package model;

import java.time.LocalDate;

public class Book extends LibraryItem{

    private String genre;

    public Book(String title, String author, int year, LocalDate dateAdd, boolean available, String genre) {
        super(title, author, year, dateAdd, available);
        this.genre = genre;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public void printInfo() {
        System.out.println(getBaseInfo());
        System.out.println("Жанр: " + getGenre());
    }
}
