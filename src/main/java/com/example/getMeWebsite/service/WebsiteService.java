package com.example.getMeWebsite.service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.example.getMeWebsite.dto.ChatRequestDTO;
import com.example.getMeWebsite.dto.ChatResponseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class WebsiteService {

    private final WebClient webClient;

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    public WebsiteService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .baseUrl("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent")
                .build();
    }

    public String generateWithGemini(String topic) {
        
        try {
            String prompt = """
                You are an expert web developer. Given a topic, you MUST output only a complete HTML5 document:
                - Start with <!DOCTYPE html>, end with </html>.
                - Include inline <style> and <script> tags with CSS and JS.
                - Do NOT include any additional text, comments, Markdown, explanation, or JSON.
                - Do NOT add surrounding code fences like ```html or ```.
                - Build complete app with full functionality
                Topic: %s
                """.formatted(topic);
                
            String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=" + geminiApiKey;
        
            ChatRequestDTO request = new ChatRequestDTO(prompt);
        
            String response =  webClient.post()
                    .uri(url)
                    .header("Content-Type", "application/json")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            return extractHtmlFromResponse(response);
        } catch (Exception e) {
            return "Error";
        }
    }
    

    private String extractHtmlFromResponse(String response) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            ChatResponseDTO responseDTO = objectMapper.readValue(response, ChatResponseDTO.class);
            return responseDTO
                    .getCandidates()
                    .get(0)
                    .getContent()
                    .getParts()
                    .get(0)
                    .getText()
                    .replaceAll("^```html\\n|\\n```$", "");
        } catch (Exception e) {
            e.printStackTrace();
            return "<h1>Failed to extract HTML</h1>";
        }
    }
    
}
