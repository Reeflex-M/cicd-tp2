package com.devops.cicd.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class UserServiceTest {

    private final UserService userService = new UserService();

    @Test
    @DisplayName("Devrait créer un utilisateur valide et normaliser l'email")
    void shouldRegisterValidUser() {
        User user = userService.register("  alice@test.com  ", "StrongP@ss1", Role.USER);
        
        assertEquals("alice@test.com", user.getEmail());
        assertEquals(Role.USER, user.getRole());
        assertFalse(user.canAccessAdminArea());
    }

    @Test
    @DisplayName("Devrait autoriser l'accès admin pour le rôle ADMIN")
    void shouldAllowAdminAccess() {
        User admin = userService.register("admin@test.com", "StrongP@ss1", Role.ADMIN);
        assertTrue(admin.canAccessAdminArea());
    }

    @Test
    @DisplayName("Devrait lever une exception pour un email invalide")
    void shouldThrowForInvalidEmail() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.register("invalide-email", "StrongP@ss1", Role.USER);
        });
        assertEquals("email must be valid", exception.getMessage());
    }

    @Test
    @DisplayName("Devrait lever une exception pour un rôle null")
    void shouldThrowForNullRole() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            userService.register("test@test.com", "StrongP@ss1", null);
        });
        assertEquals("role must not be null", exception.getMessage());
    }  
}
