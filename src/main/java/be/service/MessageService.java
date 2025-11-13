package be.service;

import be.config.JpaConfig;
import be.entity.Message;
import be.entity.User;
import be.repository.MessageRepository;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Objects;

public class MessageService {
    MessageRepository messageRepository = new MessageRepository();

    public void saveMessage(Message message) {
        EntityManager em = JpaConfig.getEntityManager();
        messageRepository.saveMessage(em, message);
        em.close();
    }

    public Message findMessageById(int messageId) {
        EntityManager em = JpaConfig.getEntityManager();
        Message message = messageRepository.findMessageById(em, messageId);
        em.close();
        return message;
    }

    public List<Message> findAllMessage() {
        EntityManager em = JpaConfig.getEntityManager();
        List<Message> messages = messageRepository.findAllMessages(em);
        em.close();
        return messages;
    }
    public List<Message> findMessagesBySender(User user) {
        EntityManager em = JpaConfig.getEntityManager();
        List<Message> messages = messageRepository.findMessagesBySender(em, user);
        em.close();
        return messages;
    }

    public void updateMessage(int messageId, String newSubject, String newContent) {
        EntityManager em = JpaConfig.getEntityManager();
        messageRepository.updateMessage(em, messageId, newSubject, newContent);
        em.close();
    }

    public void deleteMessage(int messageId) {
        EntityManager em = JpaConfig.getEntityManager();
        messageRepository.deleteMessage(em, messageId);
        em.close();
    }

    public List<Object[]> getMessageStats() {
        EntityManager em = JpaConfig.getEntityManager();
        List<Object[]> stats = messageRepository.getMessages(em);
        em.close();
        return stats;
    }
}
