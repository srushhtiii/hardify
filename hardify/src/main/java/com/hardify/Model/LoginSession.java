package com.hardify.Model;

public class LoginSession {
    private static String loggedInEmail;
    private static String loggedInUsername;
    private static String loggedInRole;

    public static void setLoggedInEmail(String email) {
        loggedInEmail = email;
    }

    public static String getLoggedInEmail() {
        return loggedInEmail;
    }

    public static void setLoggedInUsername(String username) {
        loggedInUsername = username;
    }

    public static String getLoggedInUsername() {
        return loggedInUsername;
    }

    public static void setLoggedInRole(String role) {
        loggedInRole = role;
    }

    public static String getLoggedInRole() {
        return loggedInRole;
    }

    public static void clear() {
        loggedInEmail = null;
        loggedInUsername = null;
        loggedInRole = null;
    }

    private static String loggedInVendorCompanyName;

    public static void setLoggedInVendorCompanyName(String companyName) {
        loggedInVendorCompanyName = companyName;
    }

    public static String getLoggedInVendorCompanyName() {
        return loggedInVendorCompanyName;
    }
}
