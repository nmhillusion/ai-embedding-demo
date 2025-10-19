package tech.nmhillusion.ai_embedding_demo;

import com.google.genai.Client;
import com.google.genai.types.ContentEmbedding;
import com.google.genai.types.EmbedContentConfig;
import com.google.genai.types.EmbedContentResponse;

import java.text.MessageFormat;
import java.util.List;
import java.util.Optional;

/**
 * created by: nmhillusion
 * <p>
 * created date: 2025-10-19
 */
public class EmbeddingContentService {

    public String embedContent(String prompt) {
        // The Client will automatically pick up the API key from the
        // GOOGLE_API_KEY environment variable.
        try (Client client = new Client()) {

            String modelName = "gemini-embedding-001";

            // The text(s) you want to get an embedding for
            List<String> textsToEmbed = List.of(
                    "What is the capital of France?",
                    "Paris is the capital and most populous city of France.",
                    "How do I bake a chocolate cake?"
            );

            // Optional: Configure the task type for better performance.
            // Common task types include:
            // RETRIEVAL_QUERY, RETRIEVAL_DOCUMENT, SEMANTIC_SIMILARITY, etc.
            final EmbedContentConfig config = EmbedContentConfig.builder()
                    .taskType("SEMANTIC_SIMILARITY")
                    // Optional: You can reduce the output dimension (default is 3072)
                    // .setOutputDimensionality(768)
                    .build();

            System.out.println("Generating embeddings for " + textsToEmbed.size() + " texts...");

            final EmbedContentResponse response = client.models.embedContent(
                    modelName,
                    textsToEmbed,
                    config
            );

            final Optional<List<ContentEmbedding>> embeddingsOpt = response.embeddings();
            if (embeddingsOpt.isEmpty()) {
                throw new IllegalStateException("No embeddings returned");
            }

            final List<ContentEmbedding> embeddings = embeddingsOpt.get();

            final StringBuilder sb = new StringBuilder();

            for (int i = 0; i < embeddings.size(); i++) {
                final ContentEmbedding embedding = embeddings.get(i);
                final List<Float> values = embedding.values().orElse(List.of());

                System.out.println("\nText: \"" + textsToEmbed.get(i) + "\"");
                System.out.println("Dimension: " + values.size());

                // Print the first 5 values of the vector (for brevity)
                System.out.print("Vector (first 5): [");
                for (int j = 0; j < Math.min(5, values.size()); j++) {
                    System.out.printf("%.4f%s", values.get(j), (j < 4) ? ", " : "");
                }
                System.out.println("...]");

                sb.append(
                        MessageFormat.format(
                                "\n[Embedding: {0}]: {1}",
                                i,
                                values.size()
                        )
                );
            }

            return sb.toString();
        }
    }
}
