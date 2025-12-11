package sprint;

import java.util.Arrays;

public class AnagramChecker {
    public static boolean areAnagrams(String str1, String str2) {
        
        // 1. Handle null inputs. If one is null and the other isn't, they are not anagrams.
        if (str1 == null || str2 == null) {
            return (str1 == null ? str2 == null : str1.equals(str2));
        }

        // 2. Quick length check. If lengths are different, they cannot be anagrams.
        if (str1.length() != str2.length()) {
            return false;
        }
        
        // 3. Normalize strings (to lowercase) and convert to character arrays.
        char[] array1 = str1.toLowerCase().toCharArray();
        char[] array2 = str2.toLowerCase().toCharArray();

        // 4. Sort both character arrays.
        Arrays.sort(array1);
        Arrays.sort(array2);
        
        // 5. Compare the sorted arrays. If they are anagrams, the sorted arrays must be equal.
        return Arrays.equals(array1, array2);
    }
}
