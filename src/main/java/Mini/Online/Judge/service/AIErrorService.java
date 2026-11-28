package Mini.Online.Judge.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;
import java.util.Map;

@Service
public class AIErrorService {

    private final RestClient restClient;
    private final String apiKey;

    public AIErrorService(@Value("${gemini.api.key}") String apiKey) {
        this.restClient = RestClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com")
                .build();
        this.apiKey = apiKey;
    }

    public String explainError(String code, String errorMessage) {
        if (apiKey == null || apiKey.isBlank()) {
            return "Gemini API key is missing in application.properties.";
        }

        String prompt = """
                You are a Java programming error assistant.

                Explain this Java error in simple language.

                Submitted Java code:
                %s

                Error message:
                %s

                Explain:
                1. Why this error occurred.
                2. Which line has the problem.
                3. How to fix it.

                Do not provide the complete solution.
                """.formatted(code, errorMessage);

        Map<String, Object> requestBody = Map.of(
                "contents",
                List.of(
                        Map.of(
                                "parts",
                                List.of(
                                        Map.of("text", prompt)
                                )
                        )
                )
        );

        try {
            Map<?, ?> response = restClient.post()
                    .uri("/v1beta/models/gemini-3.5-flash-lite:generateContent")
                    .header("x-goog-api-key", apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(requestBody)
                    .retrieve()
                    .body(Map.class);

            if (response == null) {
                return "Empty response from Gemini API.";
            }

            Object candidates = response.get("candidates");
            if (!(candidates instanceof List<?> candidateList) || candidateList.isEmpty()
                    || !(candidateList.get(0) instanceof Map<?, ?> candidate)) {
                return "No explanation candidates returned.";
            }

            Object content = candidate.get("content");
            if (!(content instanceof Map<?, ?> contentMap)) {
                return "Invalid response format from Gemini.";
            }

            Object parts = contentMap.get("parts");
            if (!(parts instanceof List<?> partList) || partList.isEmpty()
                    || !(partList.get(0) instanceof Map<?, ?> part)) {
                return "No text content in Gemini response.";
            }

            Object text = part.get("text");
            return text instanceof String ? (String) text : "Unable to parse explanation.";

        } catch (RestClientResponseException e) {
            return "Gemini API Error (" + e.getStatusCode() + "): " + e.getResponseBodyAsString();
        } catch (Exception e) {
            return "Failed to connect to Gemini API: " + e.getMessage();
        }
    }
}