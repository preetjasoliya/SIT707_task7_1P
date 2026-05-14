package web.service;

/**
 * Business logic for login authentication.
 */
public class LoginService {

    private static final String VALID_USERNAME = "preet";
    private static final String VALID_PASSWORD = "preet_pass";
    private static final String VALID_DOB = "2003-11-19";

    public static boolean login(String username, String password, String dob) {

        if (username == null || password == null || dob == null) {
            return false;
        }

        String cleanedUsername = username.trim();
        String cleanedPassword = password.trim();
        String cleanedDob = dob.trim();

        if (cleanedUsername.isEmpty() || cleanedPassword.isEmpty() || cleanedDob.isEmpty()) {
            return false;
        }

        return VALID_USERNAME.equals(cleanedUsername)
                && VALID_PASSWORD.equals(cleanedPassword)
                && VALID_DOB.equals(cleanedDob);
    }
}