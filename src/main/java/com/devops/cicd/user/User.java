package com.devops.cicd.user;

import com.devops.cicd.PasswordPolicy;

public final class User {

    private final String email;
    private final String password;
    private final Role role;

    public User(String email, String password, Role role) {
        if (role == null) {
            throw new IllegalArgumentException("role must not be null");
        }

        String normalizedEmail = (email != null) ? email.trim() : null;
        if (!EmailValidator.isValid(normalizedEmail)) {
            throw new IllegalArgumentException("email must be valid");
        }

        if (!PasswordPolicy.isStrong(password)) {
            throw new IllegalArgumentException("password must be strong");
        }

        this.email = normalizedEmail;
        this.password = password; 
        this.role = role;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }

    public boolean canAccessAdminArea() {
        return this.role == Role.ADMIN;
    }
}
