package be;

import be.entity.Message;
import be.entity.User;
import be.service.MessageService;
import be.service.UserService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class MainApp {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("messagePU");
        EntityManager em = emf.createEntityManager();

        MessageService messageService = new MessageService();
        UserService userService = new UserService();

        // Gebruikers aanmaken
        User u1 = new User("Jan", "Peeters", "Kerkstraat 5", "Gent");
        User u2 = new User("Els", "Vermeulen", "Markt 10", "Brugge");

        // Gebruikers opslaan
        userService.saveUser(u1);
        userService.saveUser(u2);

        // Alle gebruikers tonen
        System.out.println("Alle gebruikers:");
        userService.findAllUsers()
                .forEach(u -> System.out.println(u.getId() + ": " + u.getFirstName() + " " + u.getLastName()));

        // Bericht aanmaken
        Message m1 = new Message("Hallo", "Hoe gaat het?", u1, u2);
        messageService.saveMessage(m1);

        // Alle berichten ophalen
        System.out.println("\nAlle berichten:");
        messageService.findAllMessage()
                .forEach(m -> System.out.println(
                        "Van: " + m.getFromUser().getFirstName() +
                                " -> Aan: " + m.getToUser().getFirstName() +
                                " | Onderwerp: " + m.getSubject() +
                                " | Inhoud: " + m.getContent()
                ));

        // Alle berichten van een gebruiker tonen
        System.out.println("\nBerichten verstuurd door " + u1.getFirstName() + ":");
        messageService.findMessagesBySender(u1)
                .forEach(m -> System.out.println(
                        "Aan: " + m.getToUser().getFirstName() +
                                " | Onderwerp: " + m.getSubject() +
                                " | Inhoud: " + m.getContent()
                ));
    }
}
