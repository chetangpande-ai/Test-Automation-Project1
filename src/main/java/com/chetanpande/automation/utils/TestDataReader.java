package com.chetanpande.automation.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/**
 * Reads JSON test data from classpath resources.
 */
public final class TestDataReader {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private TestDataReader() {
        // Utility class.
    }

    /**
     * Reads a named JSON object as a map.
     *
     * @param resourcePath classpath resource path
     * @param objectName top-level JSON object name
     * @return object values
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> readObject(String resourcePath, String objectName) {
        try (InputStream inputStream = TestDataReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Unable to find test data file: " + resourcePath);
            }
            Map<String, Object> data = OBJECT_MAPPER.readValue(inputStream, new TypeReference<>() {
            });
            Object object = data.get(objectName);
            if (!(object instanceof Map)) {
                throw new IllegalArgumentException("Unable to find object in test data: " + objectName);
            }
            return (Map<String, Object>) object;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read test data file: " + resourcePath, exception);
        }
    }
}
