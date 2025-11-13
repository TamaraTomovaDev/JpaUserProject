package service;

import be.config.JpaConfig;
import be.entity.User;
import be.service.UserService;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {
    private static UserService userService;
    private static EntityManager em;

    @BeforeAll
    static void setup() {
        userService = new UserService();
        em = JpaConfig.getEntityManager();
    }

    @AfterAll
    static void tearDown() {
        em.close();
    }

    @Test
    void testSaveUser() {
        User user = new User("Tamara", "Tomova", "Straat 1", "Brussel");
        userService.saveUser(user);

        assertTrue(user.getId() > 0);
    }

    @Test
    void testFindUserById() {
        User user = new User("Tamara", "Tomova", "Straat 1", "Antwerpen");
        userService.saveUser(user);

        User found = userService.findUserById(user.getId());
        assertNotNull(found);
        assertEquals("Tamara", found.getFirstName());
        assertEquals("Tomova", found.getLastName());
    }

    @Test
    void testFindAllUsers() {
        List<User> users = userService.findAllUsers();
        assertFalse(users.isEmpty());
    }

    @Test
    void testUpdateUser() {
        User user = new User("Tamara", "Tomova", "Straat 2", "Gent");
        userService.saveUser(user);

        userService.updateUser(user.getId(), "Brugge");
        User updated = userService.findUserById(user.getId());

        assertEquals("Brugge", updated.getCity());
    }

    @Test
    void testDeleteUser() {
        User user = new User("Tamara", "Tomova", "Straat 1", "Leuven");
        userService.saveUser(user);

        int id = user.getId();
        userService.deleteUser(id);

        User deleted = userService.findUserById(id);
        assertNull(deleted);
    }
}
