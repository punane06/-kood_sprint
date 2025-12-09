package sprint;

import java.util.ArrayList;
import java.util.List;

public class ArrayFilter {
    
    /**
     * Filters out subarrays whose element sum is less than the given minimum value.
     * * @param array The input 2D array (int[][]).
     * @param minValue The minimum sum required for a subarray to be kept.
     * @return The filtered 2D array (int[][]).
     */
    public int[][] filterBySum(int[][] array, int minValue) {
        
        // 1. Initialize a list to hold the subarrays that meet the filtering criteria.
        // We use a List because the final size of the result is unknown.
        List<int[]> filteredRows = new ArrayList<>();
        
        // 2. Traverse the 2D array, iterating through each subarray (row).
        for (int[] row : array) {
            
            int currentSum = 0;
            
            // 3. Calculate the sum of elements in the current row.
            for (int element : row) {
                currentSum += element;
            }
            
            // 4. APPLY FILTER CRITERIA: Keep the row if the sum is NOT lower than minValue 
            // (i.e., sum is greater than or equal to minValue).
            if (currentSum >= minValue) {
                
                // Add the entire subarray (row reference) to the results list.
                filteredRows.add(row);
            }
        }
        
        // 5. Convert the List<int[]> back to the required int[][] type and return.
        // We use the toArray method, passing a correctly sized array for efficiency.
        /* return filteredRows.toArray(new int[filteredRows.size()][]); */
        return filteredRows.toArray(int[][]::new);
    }
}