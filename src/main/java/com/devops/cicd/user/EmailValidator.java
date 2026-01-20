package com.devops.cicd.user;

public final class EmailValidator {

    private EmailValidator() {}

    public static boolean isValid(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        int firstAt = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        if (firstAt == -1 || firstAt != lastAt) {
            return false;
        }

        String domainPart = email.substring(firstAt + 1);
        return domainPart.contains(".");
    }
}
