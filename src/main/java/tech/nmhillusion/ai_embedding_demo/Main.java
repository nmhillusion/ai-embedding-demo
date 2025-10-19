package tech.nmhillusion.ai_embedding_demo;

import tech.nmhillusion.n2mix.helper.log.LogHelper;
import tech.nmhillusion.n2mix.helper.log.MixLogger;

/**
 * created by: nmhillusion
 * <p>
 * created date: 2025-10-19
 */

public class Main {
    private static final MixLogger LOGGER = LogHelper.getLogger(Main.class);

    private static void testGenerateContent() {
        final GenerateContentService service = new GenerateContentService();

        final String question = "Explain how AI works in a few words";
        final String answer = service.generateContent(
                question
        );

        LOGGER.info(
                "Question: {}\nAnswer: {}",
                question,
                answer
        );
    }

    private static void testEmbeddingContent() {
        final EmbeddingContentService service = new EmbeddingContentService();
        final String question = "What is the meaning of life?";
        final String answer = service.embedContent(
                question
        );

        LOGGER.info(
                "Question: {}\nAnswer: {}",
                question,
                answer
        );
    }

    public static void main(String[] args) {
//        testGenerateContent();
        testEmbeddingContent();
    }
}