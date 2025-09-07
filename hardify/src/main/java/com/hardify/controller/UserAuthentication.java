package com.hardify.controller;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

import org.json.JSONObject;

public class UserAuthentication {

    static String PROJECT_ID = "hardify-48e17";
    static String API_KEY = "AIzaSyALZnUz74AFwlzrcBCe_8knXwFQD9_jbj0";

    public static boolean signInWithUsernamePassword(String email, String password) {

        String signIn = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY;

        try {
            URL url = new URL(signIn);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            JSONObject obj = new JSONObject();
            // obj.put("companyName",Database.getCompanyNameByEmail(email));
            obj.put("email", email);
            obj.put("password", password);
            obj.put("returnSecureToken", true);

            OutputStream os = conn.getOutputStream();// Send Request
            os.write(obj.toString().getBytes());

            // Get response Code
            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                Scanner scanner = new Scanner(conn.getInputStream());
                StringBuilder response = new StringBuilder();
                while (scanner.hasNext()) {
                    response.append(scanner.nextLine());
                }
                scanner.close();

                // You can parse the response if needed
                System.out.println("Login successful: " + response.toString());
                return true;
            } else {
                Scanner scanner = new Scanner(conn.getErrorStream());
                StringBuilder errorResponse = new StringBuilder();
                while (scanner.hasNext()) {
                    errorResponse.append(scanner.nextLine());
                }
                scanner.close();

                System.out.println("Login failed: " + errorResponse.toString());
                return false;
            }
        } catch (Exception e) {
            System.err.println("Exception occurred: " + e.getMessage());
            return false;
        }

    }

    public static boolean signUpWithUsernamePassword( String email, String password) {

        String signIn = "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + API_KEY;

        try {
            URL url = new URL(signIn);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);

            JSONObject obj = new JSONObject();
          //  obj.put("username", user);
            obj.put("email", email);
            obj.put("password", password);
            obj.put("returnSecureToken", true);

            OutputStream os = conn.getOutputStream();// Send Request
            os.write(obj.toString().getBytes());
            os.flush();
            os.close();

            // Get response Code
            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                Scanner scanner = new Scanner(conn.getInputStream());
                StringBuilder response = new StringBuilder();
                while (scanner.hasNext()) {
                    response.append(scanner.nextLine());
                }
                scanner.close();

                // You can parse the response if needed
                System.out.println("Login successful: " + response.toString());
                return true;
            } else {
                Scanner scanner = new Scanner(conn.getErrorStream());
                StringBuilder errorResponse = new StringBuilder();
                while (scanner.hasNext()) {
                    errorResponse.append(scanner.nextLine());
                }
                scanner.close();

                System.out.println("Login failed: " + errorResponse.toString());
                return false;
            }
        } catch (Exception e) {
            System.err.println("Exception occurred: " + e.getMessage());
            return false;
        }

    }

}
