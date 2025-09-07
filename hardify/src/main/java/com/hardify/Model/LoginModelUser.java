package com.hardify.Model;

public class LoginModelUser {
    private static String username;
    private static String email;

    public static void setSession(String u, String e) {
        username = u;
        email = e;
    }

    public static String getUsername() {
        return username;
    }

    public static String getEmail() {
        return email;
    }

    public static void clearSession() {
        username = null;
        email = null;
    }
}
