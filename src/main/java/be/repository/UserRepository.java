package be.repository;

import be.config.JpaConfig;
import be.entity.User;
import jakarta.persistence.EntityManager;

import java.util.List;

public class UserRepository {

    // Save(entity)
    public void saveUser(EntityManager em, User user) {
        em.getTransaction().begin();
        em.persist(user);
        em.getTransaction().commit();
    }

    // FindbyID(id)
    public User findUserById(EntityManager em, int id) {
        return em.find(User.class, id);
    }

    // FindAll()
    public List<User> findAllUsers(EntityManager em) {
        return em.createQuery("SELECT u FROM User u", User.class).getResultList();
    }

    // UpdateById(id)
    public void updateUser(EntityManager em, int id, String newCity) {
        User u = em.find(User.class, id);
        if (u != null) {
            em.getTransaction().begin();
            u.setCity(newCity);
            em.getTransaction().commit();
        }
    }

    // delete(id)
    public void deleteUser(EntityManager em, int id) {
        em.getTransaction().begin();
        User user = em.find(User.class, id);
        if(user != null) {
            em.remove(user);
        }
        em.getTransaction().commit();
    }
}
