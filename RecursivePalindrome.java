package sprint;

public class RecursivePalindrome {
    public boolean isPalindrome(String str) {
        //Null input
        if (str == null) {
            return false;
        }
        //Normalize and clean string
        String cleaned = str.toLowerCase();
        cleaned = cleaned.replaceAll("[^a-z0-9]", "");
        //Empty string or only whitespace/special characters
        if (cleaned.isEmpty()) {
            return true;
        }
        return isPalindromeHelper(cleaned, 0, cleaned.length() - 1);
    }

    private boolean isPalindromeHelper(String str, int start, int end) {
        //Base
        if (start >= end) {
            return true;
        }
        //Recursive case - n! = n * (n - 1)!
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }
        return isPalindromeHelper(str, start + 1, end - 1);
    }
}
