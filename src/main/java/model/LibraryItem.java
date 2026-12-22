package model;

import java.time.LocalDate;

public abstract class LibraryItem {
    private static int count = 1;
    private int number; //номер для предмета
    private String title;
    private String author;
    private int year;
    private LocalDate dateAdd; //дата добавления
    private boolean available; //доступность для выдачи

    public LibraryItem(String title, String author, int year, LocalDate dateAdd, boolean available) {
        this.number = count++;
        this.title = title;
        this.author = author;
        this.year = year;
        this.dateAdd = dateAdd;
        this.available = available;
    }

    public int getNumber() {
        return number;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDate getDateAdd() {
        return dateAdd;
    }

    public void setDateAdd(LocalDate dateAdd) {
        this.dateAdd = dateAdd;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract void printInfo();

    protected String getBaseInfo() {
        return "Номер: " + number + "\n" +
                "Название: " + title + "\n" +
                "Автор: " + author + "\n" +
                "Год: " + year + "\n" +
                "Дата добавления: " + dateAdd + "\n" +
                "Доступ: " + (available ? "да" : "нет");
    }
}
