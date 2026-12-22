package org.example;

import model.LibraryItem;
import model.ComicsCountry;
import model.Comics;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        ArrayList<LibraryItem> comicsList = new ArrayList<>();

        while (true) {
            System.out.println("Что хотите добавить?");
            System.out.println("0. Вывод всех элементов");
            System.out.println("1. Манга");
            System.out.println("2. Манхва");
            System.out.println("3. Маньхуа");
            System.out.println("4. Ру-комикс");
            System.out.println("5. Европа/Америка");
            System.out.println("10. Выход");
            System.out.print("Выбор: ");

            int choice = in.nextInt();
            in.nextLine();

            switch(choice) {
                case 0:
                    for (LibraryItem c : comicsList) {
                        c.printInfo();
                    }
                    break;
                case 1:
                    comicsList.add(setInfo(in, ComicsCountry.MANGA));
                    break;
                case 2:
                    comicsList.add(setInfo(in, ComicsCountry.MANHWA));
                    break;
                case 3:
                    comicsList.add(setInfo(in, ComicsCountry.MANHUA));
                    break;
                case 4:
                    comicsList.add(setInfo(in, ComicsCountry.RU_COMICS));
                    break;
                case 5:
                    comicsList.add(setInfo(in, ComicsCountry.WESTERN));
                    break;
                case 10:
                    System.out.println("Выход");
                    return;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }
    public static Comics setInfo(Scanner in, ComicsCountry country) {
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
}