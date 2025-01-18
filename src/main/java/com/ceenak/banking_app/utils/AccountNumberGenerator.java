package com.ceenak.banking_app.utils;

import java.util.UUID;

public class AccountNumberGenerator {

    public static String generateAccountNumber() {
        // Generate a UUID
        String uuid = UUID.randomUUID().toString();

        // Extract digits and truncate to 10 characters
        String accountNumber = uuid.replaceAll("[^0-9]", "").substring(0, 10);

        return accountNumber;
    }
}
