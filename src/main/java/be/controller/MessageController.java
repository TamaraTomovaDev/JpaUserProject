package be.controller;

import be.entity.Message;
import be.entity.User;
import be.service.MessageService;
import be.service.UserService;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class MessageController {
    private final Scanner scanner;
    private final MessageService messageService = new MessageService();
    private final UserService userService = new UserService();

    public MessageController(Scanner scanner) {
        this.scanner = scanner;
    }

    public void sendMessage() {
        System.out.print("Onderwerp: ");
        String subject = scanner.nextLine();
        System.out.print("Inhoud: ");
        String content = scanner.nextLine();
        System.out.print("Van gebruiker ID: ");
        int fromId = Integer.parseInt(scanner.nextLine());
        System.out.print("Naar gebruiker ID: ");
        int toId = Integer.parseInt(scanner.nextLine());

        User fromUser = userService.findUserById(fromId);
        User toUser = userService.findUserById(toId);

        if (fromUser != null && toUser != null) {
            messageService.saveMessage(new Message(subject, content, fromUser, toUser));
            System.out.println("Bericht verzonden!");
        } else {
            System.out.println("Ongeldige gebruikers-ID's!");
        }
    }

    public void listMessages() {
        List<Message> messages = messageService.findAllMessage();
        messages.forEach(m -> System.out.println(
                "ID: " + m.getMessageId() + ", Onderwerp: " + m.getSubject() +
                        ", Van: " + m.getFromUser().getFirstName() +
                        ", Naar: " + m.getToUser().getFirstName()));
    }

    public void updateMessage() {
        System.out.print("Bericht ID: ");
        int messageId = Integer.parseInt(scanner.nextLine());
        System.out.print("Nieuw onderwerp: ");
        String newSubject = scanner.nextLine();
        System.out.print("Nieuwe inhoud: ");
        String newContent = scanner.nextLine();
        messageService.updateMessage(messageId, newSubject, newContent);
        System.out.println("Bericht bijgewerkt!");
    }

    public void deleteMessage() {
        System.out.print("Bericht ID: ");
        int messageId = Integer.parseInt(scanner.nextLine());
        messageService.deleteMessage(messageId);
        System.out.println("Bericht verwijderd!");
    }

    // Aantal berichten per gebruiker tonen
    public void showReport() {
        List<Object[]> stats = messageService.getMessageStats();
        System.out.println("Aantal berichten per gebruiker: ");
        for (Object[] row : stats) {
            System.out.println(row[0] + ":" + row[1]);
        }
    }
}