package be.repository;

import be.config.JpaConfig;
import be.entity.Message;
import be.entity.User;
import jakarta.persistence.EntityManager;

import java.util.List;
import java.util.Objects;

public class MessageRepository {

    // Save(entity)
    public void saveMessage(EntityManager em,Message message) {
        em.getTransaction().begin();
        em.persist(message);
        em.getTransaction().commit();
    }

    // FindbyID(id)
    public Message findMessageById(EntityManager em, int messageId) {
        return em.find(Message.class, messageId);
    }

    // FindAll()
    public List<Message> findAllMessages(EntityManager em) {
        return em.createQuery("SELECT m FROM Message m", Message.class).getResultList();
    }

    public List<Message> findMessagesBySender(EntityManager em, User user) {
        return em.createQuery(
                        "SELECT m FROM Message m WHERE m.fromUser = :user", Message.class)
                .setParameter("user", user)
                .getResultList();
    }

    // UpdateById(id)
    public void updateMessage(EntityManager em, int messageId, String newSubject, String newContent) {
        Message m = em.find(Message.class, messageId);
        if (m != null) {
            em.getTransaction().begin();
            m.setSubject(newSubject);
            m.setContent(newContent);
            em.getTransaction().commit();
        }
    }

    // delete(id)
    public void deleteMessage(EntityManager em, int messageId) {
        em.getTransaction().begin();
        Message message = em.find(Message.class, messageId);
        if(message != null) {
            em.remove(message);
        }
        em.getTransaction().commit();
    }

    // Aantal berichten per gebruiker
    public List<Object[]> getMessages(EntityManager em) {
        return em.createQuery(
                "SELECT m.fromUser.firstName, COUNT(m) FROM Message m GROUP BY m.fromUser.firstName",
                Object[].class
        ).getResultList();
    }
}
