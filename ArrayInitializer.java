package sprint;

public class ArrayInitializer {
    public int[] fillArray(int max) {
        //Create an integer array of size max
        int[] numbers = new int[max];

        //Fill the array with values from 1 to max
        for (int i = 0; i < max; i++) {
            numbers[i] = i + 1;
        }

        //Return the populated array
        return numbers;
    }
}
