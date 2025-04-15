package com.swifta.core.enums;

import org.apache.commons.lang3.StringUtils;

public enum EventType {
    TRANSPORT, MOVIES, SPORT;

    public static EventType forValue(String value) {
        if (StringUtils.isEmpty(value)) {
            return null;
        }

        for (EventType type : values()) {
            if (type.name().equalsIgnoreCase(value)) {
                return type;
            }
        }

        return null;
    }
}
