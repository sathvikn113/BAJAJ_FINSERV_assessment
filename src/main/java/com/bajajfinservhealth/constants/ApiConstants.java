package com.bajajfinservhealth.constants;

public class ApiConstants {

    // API Endpoints
    public static final String WEBHOOK_GENERATE_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    
    // Candidate Information
    public static final String CANDIDATE_NAME = "Sathvik N";
    public static final String CANDIDATE_REG_NO = "U25UV22T040059";
    public static final String CANDIDATE_EMAIL = "sathvik.n@campusuvce.in";
    
    // Headers
    public static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String CONTENT_TYPE_JSON = "application/json";
    
    private ApiConstants() {
        // Utility class - prevent instantiation
    }
}