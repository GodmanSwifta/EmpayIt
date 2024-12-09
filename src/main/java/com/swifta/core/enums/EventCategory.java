package com.swifta.core.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum EventCategory {
    CONCERTS_AND_MUSIC_FESTIVALS,
    THEATER_AND_PERFORMING_ARTS,
    SPORTS_EVENTS,
    CONFERENCES_AND_SEMINARS,
    EXHIBITIONS_AND_TRADE_SHOWS,
    WORKSHOPS_AND_CLASSES,
    COMEDY_SHOWS,
    MOVIE_SCREENINGS,
    CULTURAL_AND_RELIGIOUS_EVENTS,
    CHARITY_EVENTS_AND_FUNDRAISERS,
    COMMUNITY_EVENTS,
    PRIVATE_PARTIES_AND_CELEBRATIONS,
    FOOD_AND_DRINK_EVENTS,
    TOURS_AND_SIGHTSEEING,
    WORK_RELATED_AND_NETWORKING_EVENTS,
    GAMING_AND_ESPORTS_TOURNAMENTS,
    EDUCATIONAL_AND_ACADEMIC_EVENTS;

    @JsonCreator
    public static EventCategory fromValue(String value) {
        for (EventCategory category : EventCategory.values()) {
            if (category.name().equalsIgnoreCase(value)) {
                return category;
            }
        }
        return null;
    }
}
