package sprint;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Transformer {

    public static int[] transform(int[] array) {
        
        // Handle edge case (null or empty array)
        if (array == null || array.length == 0) {
            return new int[0];
        }
        //Test
        // --- STEP 1: REMOVE DUPLICATES ---
        // Use a Set for fast uniqueness check, then copy to a List for ordering.
        Set<Integer> uniqueSet = new HashSet<>();
        for (int element : array) {
            uniqueSet.add(element);
        }
        List<Integer> workingList = new ArrayList<>(uniqueSet);
        
        
        // --- STEP 2: SORT IN DESCENDING ORDER ---
        // Collections.reverseOrder() ensures the list is sorted from largest to smallest.
        Collections.sort(workingList, Collections.reverseOrder());

        
        // Convert the List to an array for easier indexed manipulation in the next step.
        int[] currentArray = workingList.stream().mapToInt(i -> i).toArray();
        int n = currentArray.length;

        
        // --- STEP 3: REPLACE EVERY THIRD ELEMENT WITH THE SUM OF THE TWO PRECEDING ELEMENTS ---
        // Start index at 2 (the first "third" element: index 0, 1, [2]). Step size is 3.
        for (int i = 2; i < n; i += 3) {
            // The two preceding elements are at i-1 and i-2.
            currentArray[i] = currentArray[i - 1] + currentArray[i - 2];
        }

        
        // --- STEP 4: REVERSE THE ENTIRE ARRAY ---
        // Use the two-pointer approach for an in-place reversal.
        int start = 0;
        int end = n - 1;
        
        while (start < end) {
            // Swap elements at start and end
            int temp = currentArray[start];
            currentArray[start] = currentArray[end];
            currentArray[end] = temp;

            // Move pointers inward
            start++;
            end--;
        }
        
        // --- STEP 5: RETURN THE FINAL TRANSFORMED ARRAY ---
        return currentArray;
    }
}