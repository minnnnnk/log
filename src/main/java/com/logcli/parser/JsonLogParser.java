package com.logcli.parser;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.logcli.model.LogEntry;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class JsonLogParser implements LogParser {
    private final ObjectMapper mapper = new ObjectMapper().registerModule(new JavaTimeModule());

    @Override
    public Optional<LogEntry> parse(String line) {
        try {
            JsonNode node = mapper.readTree(line);
            
            String level = node.has("level") ? node.get("level").asText() : "UNKNOWN";
            String message = node.has("message") ? node.get("message").asText() : "";
            
            LocalDateTime timestamp = LocalDateTime.now();
            if (node.has("timestamp")) {
                try {
                    String tsStr = node.get("timestamp").asText();
                    timestamp = LocalDateTime.parse(tsStr, DateTimeFormatter.ISO_DATE_TIME);
                } catch (Exception e) {
                    // Skip or use current time
                }
            }

            return Optional.of(new LogEntry(timestamp, level, message, line));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
