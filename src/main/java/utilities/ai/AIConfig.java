package utilities.ai;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AIConfig {

    private static final Properties properties = new Properties();

    private static boolean loaded = false;

    private AIConfig() {
    }

    private static synchronized void load() {

        if (loaded) {
            return;
        }

        File configFile =
                new File("ai.properties");

        if (configFile.exists()) {

            try (InputStream input =
                         new FileInputStream(configFile)) {

                properties.load(input);

            } catch (IOException e) {

                System.out.println(
                        "AI config file could not be read : "
                                + e.getMessage());
            }
        }

        loaded = true;
    }

    public static boolean isEnabled() {

        load();

        return !"false".equalsIgnoreCase(
                properties.getProperty("enabled", "true"));
    }

    public static String getApiKey() {

        load();

        String fromEnv =
                System.getenv("GROQ_API_KEY");

        if (fromEnv != null && !fromEnv.trim().isEmpty()) {
            return fromEnv.trim();
        }

        String fromFile =
                properties.getProperty("apiKey", "");

        return fromFile.trim();
    }

    public static String getBaseUrl() {

        load();

        String fromFile =
                properties.getProperty("baseUrl", "");

        if (!fromFile.trim().isEmpty()) {
            return fromFile.trim();
        }

        return "https://api.groq.com/openai/v1";
    }

    public static String getModel() {

        load();

        String fromFile =
                properties.getProperty("model", "");

        if (!fromFile.trim().isEmpty()) {
            return fromFile.trim();
        }

        return "llama-3.3-70b-versatile";
    }
}
