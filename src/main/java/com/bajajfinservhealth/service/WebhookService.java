package com.bajajfinservhealth.service;

import com.bajajfinservhealth.constants.ApiConstants;
import com.bajajfinservhealth.constants.SqlQueries;
import com.bajajfinservhealth.model.SolutionRequest;
import com.bajajfinservhealth.model.WebhookRequest;
import com.bajajfinservhealth.model.WebhookResponse;
import com.bajajfinservhealth.util.LoggerUtil;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {

    private final RestTemplate restTemplate;

    public WebhookService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void executeWorkflow() {
        try {
            LoggerUtil.printHeader();
            
            // Step 1: Generate Webhook
            WebhookResponse webhookResponse = generateWebhook();
            
            // Step 2: Submit SQL Solution
            submitSolution(webhookResponse);
            
            LoggerUtil.printSuccess();
            
        } catch (Exception e) {
            LoggerUtil.printError(e);
        }
    }

    private WebhookResponse generateWebhook() {
        LoggerUtil.printSectionHeader("Step 1: Generating Webhook");
        
        // Prepare request
        WebhookRequest request = new WebhookRequest(
            ApiConstants.CANDIDATE_NAME,
            ApiConstants.CANDIDATE_REG_NO,
            ApiConstants.CANDIDATE_EMAIL
        );
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<WebhookRequest> requestEntity = new HttpEntity<>(request, headers);
        
        LoggerUtil.logRequest("POST", ApiConstants.WEBHOOK_GENERATE_URL, request.toString());
        
        // Make API call
        ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(
            ApiConstants.WEBHOOK_GENERATE_URL,
            requestEntity,
            WebhookResponse.class
        );
        
        WebhookResponse webhookResponse = response.getBody();
        LoggerUtil.logResponse(response.getStatusCode().toString(), webhookResponse.toString());
        LoggerUtil.logWebhookDetails(webhookResponse.getWebhook(), webhookResponse.getAccessToken());
        
        return webhookResponse;
    }

    private void submitSolution(WebhookResponse webhookResponse) {
        LoggerUtil.printSectionHeader("Step 2: Submitting SQL Solution");
        
        String sqlQuery = SqlQueries.QUESTION_1_HIGHEST_SALARY_NOT_FIRST_DAY;
        LoggerUtil.logSqlQuery(sqlQuery);
        
        // Prepare solution request
        SolutionRequest solutionRequest = new SolutionRequest(sqlQuery);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set(ApiConstants.HEADER_AUTHORIZATION, webhookResponse.getAccessToken());
        HttpEntity<SolutionRequest> requestEntity = new HttpEntity<>(solutionRequest, headers);
        
        LoggerUtil.logRequest("POST", webhookResponse.getWebhook(), "JWT Token");
        
        // Make API call
        ResponseEntity<String> response = restTemplate.postForEntity(
            webhookResponse.getWebhook(),
            requestEntity,
            String.class
        );
        
        LoggerUtil.logSubmissionResult(response.getStatusCode().toString(), response.getBody());
    }
}