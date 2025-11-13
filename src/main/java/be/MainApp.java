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

        // Gebruikers aanmaken en opslaan
        User u1 = new User("Jan", "Peeters", "Kerkstraat 5", "Gent");
        User u2 = new User("Els", "Vermeulen", "Markt 10", "Brugge");

        userService.saveUser(u1);
        userService.saveUser(u2);

        // Alle gebruikers tonen
        System.out.println("Alle gebruikers:");
        userService.findAllUsers()
                .forEach(u -> System.out.println(u.getId() + ": " + u.getFirstName() + " " + u.getLastName()));

        // Bericht aanmaken en opslaan
        Message m1 = new Message("Hallo", "Hoe gaat het?", u1, u2);
        Message m2 = new Message("Afwezig", "Ik kom niet. Ik ben ziek.", u2, u1);
        messageService.saveMessage(m1);
        messageService.saveMessage(m2);

        // Alle berichten tonen
        System.out.println("\nAlle berichten:");
        messageService.findAllMessage().forEach(m -> {
            System.out.println("---------------");
            System.out.println("Van: " + m.getFromUser().getFirstName() + " " + m.getFromUser().getLastName());
            System.out.println("Aan: " + m.getToUser().getFirstName() + " " + m.getToUser().getLastName());
            System.out.println("Onderwerp: " + m.getSubject());
            System.out.println("Inhoud: " + m.getContent());
        });

        // UPDATE gebruiker
        System.out.println("\nUpdate gebruiker: ");
        userService.updateUser(u1.getId(), "Antwerpen");

        // UPDATE bericht
        System.out.println("\nUpdate bericht: ");
        messageService.updateMessage(m2.getMessageId(), "Genezen", "Ik kom.");

        // Alle berichten van een gebruiker tonen
        System.out.println("\nBerichten verstuurd door " + u1.getFirstName() + ":");
        messageService.findMessagesBySender(u1).forEach(m -> {
            System.out.println("---------------");
            System.out.println("Aan: " + m.getToUser().getFirstName() + " " + m.getToUser().getLastName());
            System.out.println("Onderwerp: " + m.getSubject());
            System.out.println("Inhoud: " + m.getContent());
        });


        System.out.println("\nBerichten verstuurd door " + u2.getFirstName() + ":");
        messageService.findMessagesBySender(u2).forEach(m -> {
            System.out.println("---------------");
            System.out.println("Aan: " + m.getToUser().getFirstName() + " " + m.getToUser().getLastName());
            System.out.println("Onderwerp: " + m.getSubject());
            System.out.println("Inhoud: " + m.getContent());
        });

    }
}
