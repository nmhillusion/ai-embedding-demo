package tech.nmhillusion.ai_embedding_demo;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

/**
 * created by: nmhillusion
 * <p>
 * created date: 2025-10-19
 */
public class GenerateContentService {
    public String generateContent(String prompt) {
        try (Client client = new Client()) {

            final GenerateContentResponse response =
                    client.models.generateContent(
                            "gemini-2.5-flash",
                            prompt,
                            null);

            return response.text();
        }
    }

}
