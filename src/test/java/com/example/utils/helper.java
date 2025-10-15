package com.example.utils;

import java.security.SecureRandom;
import java.util.UUID;

public class helper {
    public static String generateRRN() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < 13; i++) {
        int hex = (int) (Math.random() * 16);
        sb.append(Integer.toHexString(hex));
    }
    return sb.toString().toUpperCase();
}
/******************************************************************************* */
public static String generatesettlementCycleId() {
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < 11; i++) {
        int hex = (int) (Math.random() * 16);
        sb.append(Integer.toHexString(hex));
    }
    return sb.toString().toUpperCase();
}
/**************************************************************************** */
public static String generateTxRef(boolean isSuccess) {
        String marker = isSuccess ? "1111" : "9999";

        // Generate base UUID and remove hyphens
        String uuid = UUID.randomUUID().toString().replace("-", "");

        // Ensure 32 characters
        if (uuid.length() < 32) {
            uuid = String.format("%032x", Long.parseLong(uuid));
        }

        // Apply marker
        String finalUuid = uuid.substring(0, uuid.length() - 4) + marker ;    // ends with marker        
// Format back to UUID-like string
        return finalUuid.replaceFirst(
                "(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})",
                "$1-$2-$3-$4-$5"
        );
    }
/******************************************************************************** */
public static String generateTxRefWhileDown(boolean isSuccess) {
        String marker = isSuccess ? "ffff" : "9999";

        // Generate base UUID and remove hyphens
        String uuid = UUID.randomUUID().toString().replace("-", "");

        // Ensure 32 characters
        if (uuid.length() < 32) {
            uuid = String.format("%032x", Long.parseLong(uuid));
        }

        // Apply marker
        String finalUuid = uuid.substring(0, uuid.length() - 4) + marker ;    // ends with marker        
// Format back to UUID-like string
        return finalUuid.replaceFirst(
                "(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})",
                "$1-$2-$3-$4-$5"
        );
    }
/************************************************************************** */
public static String testingGenerateZpk(boolean isSuccess) {
        SecureRandom random = new SecureRandom();
    byte[] keyBytes = new byte[16]; // 16 = double-length DES key (128-bit)
    
    String hexKey;
    while (true) {
        // Generate random key
        random.nextBytes(keyBytes);
        StringBuilder sb = new StringBuilder();
        for (byte b : keyBytes) {
            sb.append(String.format("%02X", b));
        }
        hexKey = sb.toString();

        // Extract last 4 digits
        String last4 = hexKey.substring(hexKey.length() - 4);

        if (isSuccess) {
            // Ensure it does NOT end with 9999
            if (!last4.equals("9999")) {
                break;
            }
        } else {
            // Force it to end with 9999
            hexKey = hexKey.substring(0, hexKey.length() - 4) + "9999";
            break;
        }
    }

    return hexKey;
    }
/********************************************************************************** */
}
