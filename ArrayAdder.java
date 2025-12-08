package sprint;

public class ArrayAdder {
    public static int[] concatArrays(int[] arr1, int[] arr2) {
        //Calculate the lenght for the new resulting array
        int arrayLength = arr1.length + arr2.length;
        //VCreate new array
        int[] result = new int [arrayLength];
        //This variable tracks the current insertion index in the 'result' array
        int currentPosition = 0;
        //Copy elements from arr1
        for (int element : arr1) {
            result[currentPosition] = element;
            currentPosition++;
        }
        //Copy elements from arr2
        //The currentPosition automatically starts after the last element of arr1
        for (int element : arr2) {
            result[currentPosition] = element;
            currentPosition++;
        }
        //return newly concatenated array
        return result;
    }
}
