package sprint;

public class ArraySorter {
    public double[] sortArray(double[] arr) {
        // If the array is null or has 0/1 elements, it's already sorted.
        if (arr == null || arr.length<= 1) {
            return arr;
        } 

        int n = arr.length;

        // Outer loop (Passes): Runs n-1 times.
        // It ensures every element gets a chance to 'bubble' to its correct position.
        for (int i = 0; i < n - 1; i++) {
            // Inner loop (Comparisons): Compares adjacent elements.
            // We subtract 'i' because the last 'i' elements are already in place.
            for (int j = 0; j < n - 1 - i; j++) {
                
                // Compare two adjacent elements.
                // If the element on the left is greater than the element on the right, swap them (for ascending order).
                if (arr[j] > arr[j + 1]) {

                    // SWAPPING LOGIC: Uses a temporary variable (temp).
                    double temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        return arr;
    }
}
