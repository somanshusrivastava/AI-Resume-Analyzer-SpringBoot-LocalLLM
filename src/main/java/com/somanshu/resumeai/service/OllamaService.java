package com.somanshu.resumeai.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.Map;

@Service
public class OllamaService {

    private final String URL = "http://localhost:11434/api/generate";
    private final RestTemplate restTemplate = new RestTemplate();

    public String analyzeResume(String resumeText) {

        String prompt = """
You are an ATS Resume Evaluator.

Analyze the resume and strictly provide:

Resume Score: XX/100
Strengths: bullet points
Skill Gaps: bullet points
Improvements: bullet points
3 Technical Interview Questions

Keep response concise and professional.

Resume:
""" + resumeText;


        return callOllama(prompt);
    }

    private String callOllama(String prompt) {

        Map<String, Object> request = Map.of(
                "model", "qwen2:1.5b",
                "prompt", prompt,
                "stream", false,
                "options", Map.of(
                        "num_predict", 220,
                        "temperature", 0.4
                )
        );


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(request, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(URL, entity, Map.class);

        if (response.getBody() != null &&
                response.getBody().get("response") != null) {

            return response.getBody().get("response").toString();
        }

        return "No response from AI.";
    }
}
