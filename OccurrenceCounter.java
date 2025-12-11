package sprint;

public class OccurrenceCounter {
    public Integer countOccurrences(int[] arr, int element, int index) {
        //base - null and empry array
        if (arr == null || arr.length == 0) {
            return 0;
        }
        //base - invalid starting intex (neg)
        if (index < 0) {
            return 0;
        }
        //base - when to stop
        if (index >= arr.length) {
            return 0;
        }
        //check current element
        int currentCount = 0;
        if (arr[index] == element) {
            currentCount = 1;
        }
        //recursive
        return currentCount + countOccurrences(arr, element, index + 1);
    }
}
