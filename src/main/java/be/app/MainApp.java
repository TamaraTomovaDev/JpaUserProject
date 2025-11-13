package be.app;

import be.menu.UserMenu;
import be.menu.MessageMenu;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserMenu userMenu = new UserMenu(scanner);
        MessageMenu messageMenu = new MessageMenu(scanner);

        while (true) {
            System.out.println("\n------ MiniMessenger ------");
            System.out.println("1. User-Menu");
            System.out.println("2. Message-Menu");
            System.out.println("3. Afsluiten");
            System.out.print("Keuze: ");
            int keuze = Integer.parseInt(scanner.nextLine());

            switch (keuze) {
                case 1 -> userMenu.showMenu();
                case 2 -> messageMenu.showMenu();
                case 3 -> {
                    System.out.println("Programma afgesloten.");
                    return;
                }
                default -> System.out.println("Ongeldige keuze!");
            }
        }
    }
}