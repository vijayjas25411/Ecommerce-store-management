package utilities.ai;

import java.util.regex.Pattern;

public class SensitiveDataSanitizer {

    private static final Pattern PASSWORD_FIELD =
            Pattern.compile("(?i)(\"(password|passwd|pwd)\"\\s*:\\s*\")[^\"]*(\")");

    private static final Pattern TOKEN_FIELD =
            Pattern.compile("(?i)(\"(token|access[_-]?token|refresh[_-]?token|jwt)\"\\s*:\\s*\")[^\"]*(\")");

    private static final Pattern AUTH_HEADER =
            Pattern.compile("(?i)(\"(authorization|auth)\"\\s*:\\s*\")[^\"]*(\")");

    private static final Pattern BEARER_TOKEN =
            Pattern.compile("(?i)(bearer\\s+)[A-Za-z0-9._~+/=-]+");

    private static final Pattern API_KEY =
            Pattern.compile("(?i)((api[_-]?key|secret|client[_-]?secret)\\s*[=:]\\s*)(\\S+)");

    private static final Pattern BASIC_AUTH =
            Pattern.compile("(?i)basic\\s+[A-Za-z0-9+/=]+");

    private static final Pattern CREDIT_CARD =
            Pattern.compile("\\b[0-9][0-9 -]{12,18}[0-9]\\b");

    private static final Pattern WHITESPACE =
            Pattern.compile("\\s+");

    private static final int MAX_LENGTH = 1500;

    private SensitiveDataSanitizer() {
    }

    public static String sanitize(String data) {

        if (data == null || data.isEmpty()) {
            return "";
        }

        String sanitized =
                data;

        sanitized =
                PASSWORD_FIELD.matcher(sanitized)
                        .replaceAll("$1***$3");

        sanitized =
                TOKEN_FIELD.matcher(sanitized)
                        .replaceAll("$1***$3");

        sanitized =
                AUTH_HEADER.matcher(sanitized)
                        .replaceAll("$1***$3");

        sanitized =
                BEARER_TOKEN.matcher(sanitized)
                        .replaceAll("$1***");

        sanitized =
                API_KEY.matcher(sanitized)
                        .replaceAll("$1***");

        sanitized =
                BASIC_AUTH.matcher(sanitized)
                        .replaceAll("Basic ***");

        sanitized =
                CREDIT_CARD.matcher(sanitized)
                        .replaceAll("***");

        sanitized =
                WHITESPACE.matcher(sanitized)
                        .replaceAll(" ");

        if (sanitized.length() > MAX_LENGTH) {

            sanitized =
                    sanitized.substring(0, MAX_LENGTH)
                            + " ... (truncated)";
        }

        return sanitized;
    }
}
