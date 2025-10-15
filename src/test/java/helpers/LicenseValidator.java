package helpers;

import java.time.LocalDate;

public class LicenseValidator {

    private static final LocalDate EXPIRY_DATE = LocalDate.of(2025, 10, 10); // <-- set your expiry

    public static void validateExpiry() {
        LocalDate today = LocalDate.now();
        if (today.isAfter(EXPIRY_DATE)) {
            throw new RuntimeException("❌ License expired! Project cannot be executed after " + EXPIRY_DATE);
        }
    }
}
