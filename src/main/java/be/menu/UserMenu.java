package be.menu;

import be.controller.UserController;

import java.util.Scanner;

public class UserMenu {
    private final Scanner scanner;
    private final UserController userController;

    public UserMenu(Scanner scanner) {
        this.scanner = scanner;
        this.userController = new UserController(scanner);
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n------ User-Menu ------");
            System.out.println("1. Nieuwe gebruiker registreren");
            System.out.println("2. Toon alle gebruikers");
            System.out.println("3. Update gebruiker");
            System.out.println("4. Verwijder gebruiker");
            System.out.println("5. Terug naar hoofdmenu");
            System.out.print("Keuze: ");
            int keuze = Integer.parseInt(scanner.nextLine());

            switch (keuze) {
                case 1 -> userController.addUser();
                case 2 -> userController.listUsers();
                case 3 -> userController.updateUser();
                case 4 -> userController.deleteUser();
                case 5 -> { return; }
                default -> System.out.println("Ongeldige keuze!");
            }
        }
    }
}