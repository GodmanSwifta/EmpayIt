package com.swifta.core.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.swifta.core.errors.AppException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Converter
public class HashMapConverter implements AttributeConverter<Map<String, String>, String> {
    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    @Override
    public String convertToDatabaseColumn(Map<String, String> data) {
        if (data == null) {
            return null;
        }
        String json;
        try {
            json = objectMapper.writeValueAsString(data);
        } catch (final JsonProcessingException e) {
            log.error("JSON writing error", e);
            throw new AppException("Error Saving metadata");
        }
        return json;
    }

    @SuppressWarnings("unchecked")
    @Override
    public Map<String, String> convertToEntityAttribute(String json) {
        if (StringUtils.isEmpty(json)) {
            return new HashMap<>();
        }
        Map<String, String> map;
        try {
            map = objectMapper.readValue(json, Map.class);
        } catch (final JsonProcessingException e) {
            log.error("JSON reading error", e);
            throw new AppException("Error reading metadata");
        }
        return map;
    }
}
