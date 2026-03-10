import java.util.*;

public class problem1 {

    // username -> userId
    static HashMap<String, Integer> users = new HashMap<>();

    // username -> attempt count
    static HashMap<String, Integer> attempts = new HashMap<>();

    // Check username availability
    public static boolean checkAvailability(String username) {

        // Track attempt frequency
        attempts.put(username, attempts.getOrDefault(username, 0) + 1);

        return !users.containsKey(username);
    }

    // Register user
    public static void registerUser(String username, int userId) {
        users.put(username, userId);
    }

    // Suggest alternative usernames
    public static List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        for (int i = 1; i <= 3; i++) {
            String suggestion = username + i;

            if (!users.containsKey(suggestion)) {
                suggestions.add(suggestion);
            }
        }

        suggestions.add(username.replace("_", "."));

        return suggestions;
    }

    // Get most attempted username
    public static String getMostAttempted() {

        String maxUser = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : attempts.entrySet()) {

            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                maxUser = entry.getKey();
            }
        }

        return maxUser + " (" + maxCount + " attempts)";
    }

    public static void main(String[] args) {

        // Existing usernames
        registerUser("john_doe", 101);
        registerUser("admin", 1);

        System.out.println("checkAvailability(john_doe) → " +
                checkAvailability("john_doe"));

        System.out.println("checkAvailability(jane_smith) → " +
                checkAvailability("jane_smith"));

        System.out.println("Suggestions for john_doe → " +
                suggestAlternatives("john_doe"));

        // Simulate attempts
        checkAvailability("admin");
        checkAvailability("admin");
        checkAvailability("admin");

        System.out.println("Most Attempted → " +
                getMostAttempted());
    }
}
