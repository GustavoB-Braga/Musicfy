package br.com.mycompany.musics.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class IAService {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${openrouter.token}")
    private String token;

    private final String API_URL =
            "https://openrouter.ai/api/v1/chat/completions";

    public String gerarDescricaoArtista(String nomeArtista) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        String prompt = """
                Escreva uma descrição em português sobre o artista %s.
                E crie uma lista com os top 5 sucesso. (Apenas o nome da música, álbum pertecente e total de reproduções)
                Regras obrigatórias:
                - Máximo 80 caracteres por linha
                - Quebre as frases em linhas curtas
                - Não ultrapasse 80 caracteres por linha
                - Não use tabelas
                """.formatted(nomeArtista);

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "openai/gpt-oss-120b:free");

        List<Map<String, String>> messages = new ArrayList<>();

        Map<String, String> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);

        messages.add(message);

        requestBody.put("messages", messages);

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> response =
                restTemplate.exchange(API_URL, HttpMethod.POST, entity, Map.class);

        // Extraindo o texto da resposta
        List<Map<String, Object>> choices =
                (List<Map<String, Object>>) response.getBody().get("choices");

        Map<String, Object> firstChoice = choices.get(0);

        Map<String, String> messageResponse =
                (Map<String, String>) firstChoice.get("message");

        return messageResponse.get("content");
    }
}
