package com.swifta.core.enums;

import lombok.Getter;

@Getter
public enum Currency {
    NGN("\u20A6"), USD("");

    private final String currencyCode;

    Currency(String currencyCode) {
        this.currencyCode = currencyCode;
    }
}
