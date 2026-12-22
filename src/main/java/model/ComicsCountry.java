package model;

public enum ComicsCountry {
    MANGA("Япония"),
    MANHWA("Южная Корея"),
    MANHUA("Китай"),
    RU_COMICS("Россия"),
    WESTERN("Европа/Америка");

    private final String country;

    ComicsCountry(String country) {
        this.country = country;
    }

    public String getCountry() {
        return country;
    }
}
