package sprint;

import java.util.ArrayList;
import java.util.List;

public class Combinations {
    
    /**
     * Generates all possible combinations of ascending digits of length n (0-9).
     */
    public List<String> combN(int n) {
        
        List<String> result = new ArrayList<>();

        // 1. EDGE CASE: If n is invalid (length must be between 1 and 10).
        if (n <= 0 || n > 10) { 
            return result; 
        }
        
        // 2. START RECURSION: Start with an empty prefix, looking for digits starting from 0.
        generateCombinations(n, "", 0, result);
        
        return result;
    }
    
    /**
     * Recursive helper method to build combinations.
     * @param targetLength The desired final length of the combination.
     * @param currentCombo The combination built so far.
     * @param startDigit The lowest digit to consider for the next position (ensures ascending order).
     * @param result The list where final combinations are stored.
     */
    private void generateCombinations(int targetLength, String currentCombo, int startDigit, List<String> result) {
        
        // 3. BASE CASE: If the combination has reached the target length, store it and stop.
        if (currentCombo.length() == targetLength) {
            result.add(currentCombo);
            return;
        }

        // 4. RECURSIVE STEP: Iterate through possible next digits.
        for (int digit = startDigit; digit <= 9; digit++) {
            
            // OPTIMIZATION: Check if there are enough remaining digits (10 - digit) 
            // to fulfill the remaining length (targetLength - currentCombo.length()).
            int remainingLength = targetLength - currentCombo.length();
            int remainingDigits = 10 - digit;
            
            if (remainingDigits < remainingLength) {
                // Not enough digits left (digit...9) to complete the required length.
                break; 
            }
            
            // 5. Recursive call: 
            // - Append the current digit to the string.
            // - Set the next starting digit to (digit + 1) to enforce ascending order.
            generateCombinations(
                targetLength,
                currentCombo + digit,
                digit + 1, 
                result
            );
        }
    }
}