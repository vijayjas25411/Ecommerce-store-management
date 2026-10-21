package utilities.ai;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.LinkedHashMap;
import java.util.Map;

public class ChatRequestBuilder {

    private static final ObjectMapper MAPPER =
            new ObjectMapper();

    private ChatRequestBuilder() {
    }

    public static String build(String model,
                               String systemPrompt,
                               String userPrompt) {

        try {

            Map<String, Object> request =
                    new LinkedHashMap<>();

            request.put("model", model);

            request.put("temperature", 0.2);

            request.put("max_tokens", 800);

            Map<String, Object> system =
                    new LinkedHashMap<>();

            system.put("role", "system");
            system.put("content", systemPrompt);

            Map<String, Object> user =
                    new LinkedHashMap<>();

            user.put("role", "user");
            user.put("content", userPrompt);

            request.put("messages",
                    new Object[]{system, user});

            return MAPPER.writeValueAsString(request);

        } catch (Exception e) {

            throw new IllegalStateException(
                    "AI request payload could not be built : "
                            + e.getMessage(),
                    e);
        }
    }
}
