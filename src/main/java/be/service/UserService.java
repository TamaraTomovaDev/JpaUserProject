package be.service;

import be.config.JpaConfig;
import be.entity.Message;
import be.entity.User;
import be.repository.UserRepository;
import jakarta.persistence.EntityManager;

import java.util.List;

public class UserService {
    UserRepository userRepository = new UserRepository();

    public void saveUser(User user) {
        EntityManager em = JpaConfig.getEntityManager();
        userRepository.saveUser(em, user);
        em.close();
    }

    public User findUserById(int id) {
        EntityManager em = JpaConfig.getEntityManager();
        User user = userRepository.findUserById(em, id);
        em.close();
        return user;
    }

    public List<User> findAllUsers() {
        EntityManager em = JpaConfig.getEntityManager();
        List<User> users = userRepository.findAllUsers(em);
        em.close();
        return users;
    }

    public void updateUser(int id) {
        EntityManager em = JpaConfig.getEntityManager();
        userRepository.updateUser(em, id);
        em.close();
    }

    public void deleteUser(int id) {
        EntityManager em = JpaConfig.getEntityManager();
        userRepository.deleteUser(em, id);
        em.close();
    }
}
