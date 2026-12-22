package model;

import java.time.LocalDate;

public class Comics extends LibraryItem{

    private ComicsCountry country;
    private boolean isColor;
    private String illustrator;

    public Comics(String title, String author, int year, LocalDate dateAdd, boolean available, ComicsCountry country, boolean isColor, String illustrator) {
        super(title, author, year, dateAdd, available);
        this.country = country;
        this.isColor = isColor;
        this.illustrator = illustrator;
    }

    public String getIllustrator() {
        return illustrator;
    }

    public void setIllustrator(String illustrator) {
        this.illustrator = illustrator;
    }

    public boolean isColor() {
        return isColor;
    }

    public void setColor(boolean color) {
        this.isColor = color;
    }

    public ComicsCountry getCountry() {
        return country;
    }

    public void setCountry(ComicsCountry country) {
        this.country = country;
    }

    @Override
    public void printInfo() {
        System.out.println(getBaseInfo());
        System.out.println("Страна: " + country.name() + " (" + country.getCountry() + ")");
        System.out.println("Цветной: " + (isColor ? "да" : "нет"));
        System.out.println("Иллюстратор: " + illustrator);
    }
}
