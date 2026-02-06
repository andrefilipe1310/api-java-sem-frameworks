package org.example.utils;

import org.example.dtos.UserCreateDTO;
import org.example.dtos.UserResponseDTO;

import java.util.List;

/**
 * Utilitário JSON muito simples, suficiente para o protótipo.
 * - toJson(UserResponseDTO)
 * - toJson(List<UserResponseDTO>)
 * - parseUserDto(String) -> UserCreateDTO
 *
 * Observação: parser "manual" é limitado (não cobre escapes complexos, arrays aninhados, etc).
 */
public class JsonUtil {

    public static String toJson(UserResponseDTO userResponseDTO) {
        if (userResponseDTO == null) return "null";

        return "{" +
                "\"name\":" + quote(userResponseDTO.name()) + "," +
                "\"email\":" + quote(userResponseDTO.email()) +
                "}";
    }

    public static String toJson(List<UserResponseDTO> usersResponseDTO) {
        StringBuilder builder = new StringBuilder();
        builder.append("[");
        boolean isFirst = true;
        for (UserResponseDTO eachUser : usersResponseDTO) {
            if (!isFirst) builder.append(",");
            builder.append(toJson(eachUser));
            isFirst = false;
        }
        builder.append("]");
        return builder.toString();
    }

    private static String quote(String text) {
        if (text == null) return "null";
        return "\"" + text.replace("\\", "\\\\").replace("\"", "\\\"") + "\"";
    }

    public static UserCreateDTO parseUserDto(String json) {
        if (json == null || json.isBlank()) return new UserCreateDTO(null, null);
        String extractedName = extractString(json, "name");
        String extractedEmail = extractString(json, "email");
        return new UserCreateDTO(extractedName, extractedEmail);
    }

    // Extrai valor string simples: "key":"value"
    private static String extractString(String json, String key) {
        String quotedKey = "\"" + key + "\"";
        int keyIndex = json.indexOf(quotedKey);
        if (keyIndex == -1) return null;
        int colonIndex = json.indexOf(":", keyIndex + quotedKey.length());
        if (colonIndex == -1) return null;

        int scanIndex = colonIndex + 1;
        while (scanIndex < json.length() && Character.isWhitespace(json.charAt(scanIndex))) scanIndex++;

        if (scanIndex < json.length() && json.startsWith("null", scanIndex)) return null;
        if (scanIndex >= json.length() || json.charAt(scanIndex) != '"') return null;

        int valueStart = scanIndex + 1;
        StringBuilder valueBuilder = new StringBuilder();
        int currentIndex = valueStart;
        boolean escaping = false;
        while (currentIndex < json.length()) {
            char currentChar = json.charAt(currentIndex);
            if (escaping) {
                if (currentChar == '"' || currentChar == '\\' || currentChar == '/') valueBuilder.append(currentChar);
                else if (currentChar == 'n') valueBuilder.append('\n');
                else if (currentChar == 'r') valueBuilder.append('\r');
                else if (currentChar == 't') valueBuilder.append('\t');
                else valueBuilder.append(currentChar);
                escaping = false;
            } else {
                if (currentChar == '\\') {
                    escaping = true;
                } else if (currentChar == '"') {
                    break;
                } else {
                    valueBuilder.append(currentChar);
                }
            }
            currentIndex++;
        }
        return valueBuilder.toString();
    }
}