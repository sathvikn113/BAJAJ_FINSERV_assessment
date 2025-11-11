package com.bajajfinservhealth.util;

public class LoggerUtil {

    private static final String SEPARATOR = "========================================";
    private static final String NEWLINE = "\n";

    public static void printHeader() {
        System.out.println(NEWLINE + SEPARATOR);
        System.out.println("Bajaj Finserv Health Webhook Qualifier");
        System.out.println(SEPARATOR + NEWLINE);
    }

    public static void printSectionHeader(String title) {
        System.out.println(NEWLINE + SEPARATOR);
        System.out.println(title);
        System.out.println(SEPARATOR + NEWLINE);
    }

    public static void logRequest(String method, String url, String body) {
        System.out.println(method + " " + url);
        System.out.println("Request Body: " + body + NEWLINE);
    }

    public static void logResponse(String status, String body) {
        System.out.println("Webhook Generation Response:");
        System.out.println("Status Code: " + status);
        System.out.println("Response Body: " + body + NEWLINE);
    }

    public static void logWebhookDetails(String webhookUrl, String accessToken) {
        System.out.println("Extracted Data:");
        System.out.println("Webhook URL: " + webhookUrl);
        System.out.println("Access Token: " + accessToken + NEWLINE);
    }

    public static void logSqlQuery(String query) {
        System.out.println("Final SQL Query:");
        System.out.println(query + NEWLINE);
    }

    public static void logSubmissionResult(String status, String response) {
        System.out.println(NEWLINE + SEPARATOR);
        System.out.println("Submission Result");
        System.out.println(SEPARATOR);
        System.out.println("Status Code: " + status);
        System.out.println("Response: " + response + NEWLINE);
    }

    public static void printSuccess() {
        System.out.println(SEPARATOR);
        System.out.println("Process Completed Successfully!");
        System.out.println(SEPARATOR + NEWLINE);
    }

    public static void printError(Exception e) {
        System.err.println(NEWLINE + SEPARATOR);
        System.err.println("Error occurred during execution:");
        System.err.println(SEPARATOR);
        e.printStackTrace();
    }

    private LoggerUtil() {
        // Utility class - prevent instantiation
    }
}