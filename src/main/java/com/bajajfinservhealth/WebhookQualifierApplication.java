package com.bajajfinservhealth;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class WebhookQualifierApplication {

    public static void main(String[] args) {
        // Exit after execution to prevent server from running
        System.exit(SpringApplication.exit(SpringApplication.run(WebhookQualifierApplication.class, args)));
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public CommandLineRunner run(RestTemplate restTemplate) {
        return args -> {
            try {
                System.out.println("\n========================================");
                System.out.println("Bajaj Finserv Health Webhook Qualifier");
                System.out.println("========================================\n");

                // Step 1: Generate Webhook
                String webhookGenerateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
                
                Map<String, String> requestBody = new HashMap<>();
                requestBody.put("name", "Sathvik N");
                requestBody.put("regNo", "U25UV22T040059");
                requestBody.put("email", "sathvik.n@campusuvce.in");

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                HttpEntity<Map<String, String>> request = new HttpEntity<>(requestBody, headers);

                System.out.println("Step 1: Generating Webhook...");
                System.out.println("POST " + webhookGenerateUrl);
                System.out.println("Request Body: " + requestBody);
                
                ResponseEntity<Map> webhookResponse = restTemplate.postForEntity(
                    webhookGenerateUrl, 
                    request, 
                    Map.class
                );

                System.out.println("\nWebhook Generation Response:");
                System.out.println("Status Code: " + webhookResponse.getStatusCode());
                System.out.println("Response Body: " + webhookResponse.getBody());

                // Extract webhook URL and access token
                Map<String, Object> responseBody = webhookResponse.getBody();
                String webhookUrl = (String) responseBody.get("webhook");
                String accessToken = (String) responseBody.get("accessToken");

                System.out.println("\nExtracted Data:");
                System.out.println("Webhook URL: " + webhookUrl);
                System.out.println("Access Token: " + accessToken);

                // Step 2: Prepare SQL Solution
                // Question 1 (Odd Reg No): Find highest salary NOT paid on 1st day of month
                String finalQuery = "SELECT p.AMOUNT as SALARY, " +
                    "CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) as NAME, " +
                    "TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) as AGE, " +
                    "d.DEPARTMENT_NAME " +
                    "FROM PAYMENTS p " +
                    "JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID " +
                    "JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID " +
                    "WHERE DAY(p.PAYMENT_TIME) != 1 " +
                    "ORDER BY p.AMOUNT DESC " +
                    "LIMIT 1";

                System.out.println("\n========================================");
                System.out.println("Step 2: Submitting SQL Solution...");
                System.out.println("========================================");
                System.out.println("\nFinal SQL Query:");
                System.out.println(finalQuery);

                // Step 3: Submit Solution
                Map<String, String> solutionBody = new HashMap<>();
                solutionBody.put("finalQuery", finalQuery);

                HttpHeaders solutionHeaders = new HttpHeaders();
                solutionHeaders.setContentType(MediaType.APPLICATION_JSON);
                solutionHeaders.set("Authorization", accessToken);

                HttpEntity<Map<String, String>> solutionRequest = new HttpEntity<>(solutionBody, solutionHeaders);

                System.out.println("\nPOST " + webhookUrl);
                System.out.println("Authorization: " + accessToken);

                ResponseEntity<String> solutionResponse = restTemplate.postForEntity(
                    webhookUrl,
                    solutionRequest,
                    String.class
                );

                System.out.println("\n========================================");
                System.out.println("Submission Result");
                System.out.println("========================================");
                System.out.println("Status Code: " + solutionResponse.getStatusCode());
                System.out.println("Response: " + solutionResponse.getBody());
                System.out.println("\n========================================");
                System.out.println("Process Completed Successfully!");
                System.out.println("========================================\n");

            } catch (Exception e) {
                System.err.println("\n========================================");
                System.err.println("Error occurred during execution:");
                System.err.println("========================================");
                e.printStackTrace();
            }
        };
    }
}