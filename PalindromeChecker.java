package sprint;

public class PalindromeChecker {
    public static boolean isPalindrome(String input) {
        
        // Handle null input (treated as an empty string for simplicity)
        if (input == null) {
            return true;
        }
        
        // 1. Normalize the string: convert to lower case.
        String cleaned = input.toLowerCase();
        
        // 2. Remove all non-alphanumeric characters (spaces, punctuation, etc.) using regex.
        // [^a-z0-9] matches anything that is NOT a lowercase letter or a digit.
        cleaned = cleaned.replaceAll("[^a-z0-9]", "");
        
        // After cleaning, an empty string is considered a palindrome (edge case).
        if (cleaned.isEmpty()) {
            return true;
        }

        int left = 0;
        int right = cleaned.length() - 1;
        
        // 3. Use the two-pointer approach to compare characters from both ends.
        while (left < right) {
            
            // If characters do not match, return false immediately.
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            
            // Move pointers inward.
            left++;
            right--;
        }
        
        // If the loop finished, all corresponding characters matched.
        return true;
    }
}
