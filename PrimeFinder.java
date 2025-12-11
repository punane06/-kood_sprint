package sprint;

import java.util.ArrayList;
import java.util.List;

public class PrimeFinder {
    private static boolean isPrime(int number) {
        // Numbers less than or equal to 1 are not prime.
        if (number <= 1) {
            return false;
        }

        // Check for divisibility from 2 up to the square root of the number (optimization).
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        
        return true;
    }
    
    public static List<Integer> findPrimesUpTo(int limit) {
        
        // Return empty list if the limit is too low for any primes.
        if (limit < 2) {
            return new ArrayList<>();
        }
        
        List<Integer> primes = new ArrayList<>();
        
        // Iterate through all numbers starting from the first prime (2) up to the limit.
        for (int i = 2; i <= limit; i++) {
            
            // Use the helper method to check primality and add to the list if true.
            if (isPrime(i)) {
                primes.add(i);
            }
        }
        
        return primes;
    }
}
