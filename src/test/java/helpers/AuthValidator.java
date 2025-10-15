package helpers;

public class AuthValidator {
    public static void validateAuth() {
        String user = System.getenv("PROJECT_USER");
        String pass = System.getenv("PROJECT_PASS");

        if (user == null || pass == null ||
            !user.equals("sumerge") || !pass.equals("sumerge@123")) {
            throw new RuntimeException("❌ Unauthorized! Invalid username or password.");
        }
    }
}
