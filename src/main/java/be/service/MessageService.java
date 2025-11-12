package be.service;

import be.config.JpaConfig;
import be.entity.Message;
import be.entity.User;
import be.repository.MessageRepository;
import jakarta.persistence.EntityManager;

import java.util.List;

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
        return messageRepository.findMessagesBySender(user);
    }


    public void updateMessage(int messageId) {
        EntityManager em = JpaConfig.getEntityManager();
        messageRepository.updateMessage(em, messageId);
        em.close();
    }

    public void deleteMessage(int messageId) {
        EntityManager em = JpaConfig.getEntityManager();
        messageRepository.deleteMessage(em, messageId);
        em.close();
    }
}
