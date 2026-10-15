package utilities;


import org.apache.commons.io.IOUtils;

import java.io.IOException;

public class FileReadersUtils {

    @SuppressWarnings({"static-access"})
    public String extractResource(String path) throws IOException {
        try (var inputStream = getClass().getClassLoader().getResourceAsStream(path)) {
            if (inputStream == null) {
                throw new IOException("Resource not found:" + path);

            }
            return
                    IOUtils.toString(inputStream);
        }
    }
}