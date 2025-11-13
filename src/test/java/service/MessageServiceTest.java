package service;

import be.config.JpaConfig;
import be.entity.Message;
import be.entity.User;
import be.service.MessageService;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MessageServiceTest {

    private static MessageService messageService;
    private static EntityManager em;
    private static User user1;
    private static User user2;

    @BeforeAll
    public static void setup() {
        messageService = new MessageService();
        em = JpaConfig.getEntityManager();

        // Maak testgebruiker
        em.getTransaction().begin();
        user1 = new User("Tamara","Tomova","Straat 1", "Laken");
        user2 = new User("Test","Test","Straat 2", "Brussel");

        em.persist(user1);
        em.persist(user2);
        em.getTransaction().commit();
    }

    @AfterAll
    static void tearDown() {
        em.close();
    }

    @Test
    void testSaveMessage() {
        Message message = new Message("Te laat", "Ik kom later", user1, user2);
        messageService.saveMessage(message);

        // Controleer dat het ID id gegenereerd
        assertTrue(message.getMessageId() > 0);
    }

    @Test
    void testFindMessageById() {
        // Eerst een bericht opslaan
        Message message = new Message("Afwezig", "Ik ben ziek, ik kom niet", user1, user2);
        messageService.saveMessage(message);

        // Daarna ophalen
        Message found =  messageService.findMessageById(message.getMessageId());
        assertNotNull(found);
        assertEquals("Afwezig", found.getSubject());
        assertEquals("Ik ben ziek, ik kom niet", found.getContent());
    }

    @Test
    void testFindAllMessages() {
        List<Message> messages = messageService.findAllMessage();
        assertFalse( messages.isEmpty());
    }

    @Test
    void testUpdateMessage() {

        Message message = new Message("Oude titel", "Oude inhoud", user1, user2);
        messageService.saveMessage(message);

        messageService.updateMessage(message.getMessageId(), "Nieuwe titel", "Nieuwe inhoud");
        Message updated = messageService.findMessageById(message.getMessageId());

        assertEquals("Nieuwe titel", updated.getSubject());
        assertEquals("Nieuwe inhoud", updated.getContent());
    }

    @Test
    void testDeleteMessage() {
        Message message = new Message("Te laat", "Ik kom later", user1, user2);
        messageService.saveMessage(message);

        int messageId = message.getMessageId();
        messageService.deleteMessage(messageId);

        Message deleted = messageService.findMessageById(messageId);
        assertNull(deleted);
    }
}
