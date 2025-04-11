package com.swifta.core.helper;

import org.apache.commons.lang3.RandomStringUtils;

public class IdConfig {
    //TODO: GENERATE ID STRATEGY

    private static String generationStrategy(String entity) {
        return entity + System.currentTimeMillis() + "-" + RandomStringUtils.randomNumeric(6);
    }

    public static String generateRoleId() {
        return generationStrategy("rl-");
    }

    public static String generatePermissionId() {
        return generationStrategy("pem-");
    }

    public static String generateAuthUserId() {
        return generationStrategy("auth-");
    }

    public static String generateAdminId() {
        return generationStrategy("adm-");
    }

    public static String generateEventId() {
        return generationStrategy("evt-");
    }

    public static String generateMerchantId() {
        return generationStrategy("mer-");
    }

    public static String generateAgentId() {
        return generationStrategy("agt-");
    }

    public static String generateCustomerId() {
        return generationStrategy("cus-");
    }

    public static String generateBouquetId() {
        return generationStrategy("tbqq-");
    }

    public static String generateTicketId() {
        return generationStrategy("tid-");
    }

    public static String generateTransactionId() {
        return generationStrategy("trx-");
    }

    public static String generateTransactionReference() {
        return generationStrategy("txref-");
    }

    public static String generateMerchantUserId() {
        return generationStrategy("mer_user-");
    }
}
