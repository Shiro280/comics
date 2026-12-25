package org.example;

import model.LibraryItem;
import model.ComicsCountry;
import model.Comics;
import model.Book;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        ArrayList<LibraryItem> itemsList = new ArrayList<>();

        while (true) {
            System.out.println("Что хотите сделать?");
            System.out.println("0. Вывод всех элементов");
            System.out.println("1. Добавить комикс");
            System.out.println("2. Добавить книгу");
            System.out.println("3. Добавить журнал"); //будет реализовано позже
            System.out.println("4. Выход");
            System.out.print("Выбор: ");

            int choice = in.nextInt();
            in.nextLine();

            switch(choice) {
                case 0:
                    for (LibraryItem c : itemsList) {
                        c.printInfo();
                    }
                    break;
                case 1: //добавить комикс
                    actionComics(in, itemsList);
                    break;
                case 2: //добавить книгу
                    itemsList.add(createBook(in));
                    break;
                case 3: //добавить журнал
                    System.out.println("Журналы будут добавлены позже");
                    break;
                case 4:
                    System.out.println("Выход");
                    return;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    public static Comics createComics(Scanner in, ComicsCountry country) {
        System.out.print("Название: ");
        String title = in.nextLine();
        System.out.print("Автор: ");
        String author = in.nextLine();
        System.out.print("Иллюстратор: ");
        String illustrator = in.nextLine();
        System.out.print("Год: ");
        int year = in.nextInt();
        in.nextLine();
        System.out.print("Доступен: ");
        boolean available = in.nextBoolean();
        in.nextLine();
        System.out.print("Цветной: ");
        boolean isColor = in.nextBoolean();
        in.nextLine();

        return new Comics(title, author, year,
                LocalDate.now(), available, country,
                isColor, illustrator);
    }

    public static Book createBook(Scanner in) {
        System.out.print("Название: ");
        String title = in.nextLine();
        System.out.print("Автор: ");
        String author = in.nextLine();
        System.out.print("Жанр: ");
        String genre = in.nextLine();
        System.out.print("Год: ");
        int year = in.nextInt();
        in.nextLine();
        System.out.print("Доступен: ");
        boolean available = in.nextBoolean();
        in.nextLine();

        return new Book(title, author, year,
                LocalDate.now(), available, genre);
    }

    public static void actionComics(Scanner in, ArrayList<LibraryItem> comicsList) {
        System.out.println("Какой комикс хотите добавить?");

        System.out.println("1. Манга");
        System.out.println("2. Манхва");
        System.out.println("3. Маньхуа");
        System.out.println("4. Ру-комикс");
        System.out.println("5. Европа/Америка");

        System.out.print("Выбор: ");
        int choice = in.nextInt();
        in.nextLine();

        switch(choice) {
            case 1:
                comicsList.add(createComics(in, ComicsCountry.MANGA));
                break;
            case 2:
                comicsList.add(createComics(in, ComicsCountry.MANHWA));
                break;
            case 3:
                comicsList.add(createComics(in, ComicsCountry.MANHUA));
                break;
            case 4:
                comicsList.add(createComics(in, ComicsCountry.RU_COMICS));
                break;
            case 5:
                comicsList.add(createComics(in, ComicsCountry.WESTERN));
                break;
            default:
                System.out.println("Неверный выбор");
        }
    }
}