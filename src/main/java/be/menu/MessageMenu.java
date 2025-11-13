package be.menu;

import be.controller.MessageController;

import java.util.Scanner;

public class MessageMenu {
    private final Scanner scanner;
    private final MessageController messageController;

    public MessageMenu(Scanner scanner) {
        this.scanner = scanner;
        this.messageController = new MessageController(scanner);
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n------ Message-Menu ------");
            System.out.println("1. Bericht sturen");
            System.out.println("2. Berichten bekijken");
            System.out.println("3. Update bericht");
            System.out.println("4. Verwijder bericht");
            System.out.println("5. Terug naar hoofdmenu");
            System.out.println("6. Rapportage");
            System.out.print("Keuze: ");
            int keuze = Integer.parseInt(scanner.nextLine());

            switch (keuze) {
                case 1 -> messageController.sendMessage();
                case 2 -> messageController.listMessages();
                case 3 -> messageController.updateMessage();
                case 4 -> messageController.deleteMessage();
                case 5 -> { return; }
                case 6 -> messageController.showReport();
                default -> System.out.println("Ongeldige keuze!");
            }
        }
    }
}