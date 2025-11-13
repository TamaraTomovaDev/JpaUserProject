package be.controller;

import be.entity.User;
import be.service.UserService;

import java.util.List;
import java.util.Scanner;

public class UserController {
    private final Scanner scanner;
    private final UserService userService = new UserService();

    public UserController(Scanner scanner) {
        this.scanner = scanner;
    }

    public void addUser() {
        System.out.print("Voornaam: ");
        String firstName = scanner.nextLine();
        System.out.print("Achternaam: ");
        String lastName = scanner.nextLine();
        System.out.print("Adres: ");
        String address = scanner.nextLine();
        System.out.print("Stad: ");
        String city = scanner.nextLine();
        userService.saveUser(new User(firstName, lastName, address, city));
        System.out.println("Gebruiker toegevoegd!");
    }

    public void listUsers() {
        List<User> users = userService.findAllUsers();
        users.forEach(System.out::println);
    }

    public void updateUser() {
        System.out.print("Gebruiker ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Nieuwe stad: ");
        String newCity = scanner.nextLine();
        userService.updateUser(id, newCity);
        System.out.println("Gebruiker bijgewerkt!");
    }

    public void deleteUser() {
        System.out.print("Gebruiker ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        userService.deleteUser(id);
        System.out.println("Gebruiker verwijderd!");
    }
}