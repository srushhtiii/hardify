package com.hardify.Model;

public class LoginModelVendor {

    private static String username;
    private static String email;
    private static String company;
    private static String loggedInRole;

    public static void setSession(String username, String email, String company) {
        LoginModelVendor.username = username;
        LoginModelVendor.email = email;
        LoginModelVendor.company = company;
    }

    public static String getUsername() {
        return username;
    }

    public static String getEmail() {
        return email;
    }

    public static String getCompany() {
        return company;
    }

    public static void setLoggedInRole(String role) {
        loggedInRole = role;
    }

    public static String getLoggedInRole() {
        return loggedInRole;
    }
}
