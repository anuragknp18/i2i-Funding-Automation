package utilityClass;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TestDataUtil {

    private static final SecureRandom random = new SecureRandom();
    private static final Path JSON_PATH = Paths.get("testdata.json");

    // Global variables
    public static String generatedEmail;
    public static String generatedPassword;

    // Random First Name
    public static String getFirstName() {
        String[] names = {
            "ANURAG", "RAHUL", "AMIT", "ROHAN",
            "VIKAS", "KARAN", "ARJUN", "AMAN"
        };
        return names[random.nextInt(names.length)];
    }

    // Random Middle Name
    public static String getMiddleName() {
        String[] names = {
            "KUMAR", "SINGH", "RAJ", "SHARMA"
        };
        return names[random.nextInt(names.length)];
    }

    // Random Last Name
    public static String getLastName() {
        String[] names = {
            "TIWARI", "VERMA", "GUPTA", "SHARMA",
            "MISHRA", "YADAV", "SINGH"
        };
        return names[random.nextInt(names.length)];
    }

    // Random Aadhaar-like 12 digit test value
    public static String getAadhaar() {
        StringBuilder aadhaar = new StringBuilder();
        aadhaar.append(random.nextInt(8) + 2);
        for (int i = 1; i < 12; i++) {
            aadhaar.append(random.nextInt(10));
        }
        return aadhaar.toString();
    }

    // Random PAN format: 5 letters + 4 digits + 1 letter
    public static String getPAN() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder pan = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            pan.append(letters.charAt(random.nextInt(26)));
        }
        pan.append(random.nextInt(10));
        pan.append(random.nextInt(10));
        pan.append(random.nextInt(10));
        pan.append(random.nextInt(10));
        pan.append(letters.charAt(random.nextInt(26)));
        return pan.toString();
    }

    // Unique Email for every execution (stores in global variable + testdata.json)
    public static String getEmail() {
        generatedEmail = "testuser" + UUID.randomUUID()
                .toString().substring(0, 8)
                + "@gmail.com";
        saveToJson();
        return generatedEmail;
    }

    // Random 10-digit Indian mobile number
    public static String getMobile() {
        StringBuilder mobile = new StringBuilder();
        mobile.append(random.nextInt(4) + 6);
        for (int i = 1; i < 10; i++) {
            mobile.append(random.nextInt(10));
        }
        return mobile.toString();
    }

    // Random strong password (stores in global variable + testdata.json)
    public static String getPassword() {
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String special = "@#$!%&*";
        String all = upper + lower + numbers + special;

        StringBuilder password = new StringBuilder();
        password.append(upper.charAt(random.nextInt(upper.length())));
        password.append(lower.charAt(random.nextInt(lower.length())));
        password.append(numbers.charAt(random.nextInt(numbers.length())));
        password.append(special.charAt(random.nextInt(special.length())));

        for (int i = 4; i < 14; i++) {
            password.append(all.charAt(random.nextInt(all.length())));
        }

        generatedPassword = password.toString();
        saveToJson();
        return generatedPassword;
    }

    // Read email for Login test (uses global variable if in same run, else reads testdata.json)
    public static String getStoredEmail() {
        if (generatedEmail != null && !generatedEmail.isEmpty()) {
            return generatedEmail;
        }
        return readFromJson("email");
    }

    // Read password for Login test (uses global variable if in same run, else reads testdata.json)
    public static String getStoredPassword() {
        if (generatedPassword != null && !generatedPassword.isEmpty()) {
            return generatedPassword;
        }
        return readFromJson("password");
    }

    private static void saveToJson() {
        String emailVal = (generatedEmail != null) ? generatedEmail : "";
        String passVal = (generatedPassword != null) ? generatedPassword : "";
        String json = "{\n"
                + "  \"email\": \"" + emailVal + "\",\n"
                + "  \"password\": \"" + passVal + "\"\n"
                + "}";
        try {
            Files.write(JSON_PATH, json.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new RuntimeException("Failed to write credentials to testdata.json", e);
        }
    }

    private static String readFromJson(String key) {
        try {
            if (!Files.exists(JSON_PATH)) {
                throw new RuntimeException("testdata.json not found. Run register test first.");
            }
            String content = new String(Files.readAllBytes(JSON_PATH), StandardCharsets.UTF_8);
            Pattern pattern = Pattern.compile("\"" + key + "\"\\s*:\\s*\"([^\"]*)\"");
            Matcher matcher = pattern.matcher(content);
            if (matcher.find() && !matcher.group(1).isEmpty()) {
                return matcher.group(1);
            }
            throw new RuntimeException("No value found for '" + key + "' in testdata.json.");
        } catch (IOException e) {
            throw new RuntimeException("Failed to read credentials from testdata.json", e);
        }
    }
}
