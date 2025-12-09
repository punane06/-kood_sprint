package sprint;

import java.util.ArrayList;
import java.util.List;

public class ArrayModifier {
    
    // Nõutud allkiri on muudetud List<Double> tüübile
    public static ArrayList<Double> removeElementsBetween(List<Double> list, int index1, int index2) {
        
        // 1. HANDLE NULL / EMPTY LIST
        if (list == null || list.isEmpty()) {
            return (ArrayList<Double>) list;
        }

        int size = list.size();

        // 2. BOUNDS CHECK & ADJUSTMENT (Ensure indices are within [0, size])
        
        // Adjust index1 (must be >= 0 and <= size)
        if (index1 < 0) {
            index1 = 0;
        } else if (index1 > size) {
            index1 = size;
        }

        // Adjust index2 (must be >= 0 and <= size)
        if (index2 < 0) {
            index2 = 0;
        } else if (index2 > size) {
            index2 = size;
        }
        
        // 3. SWAP CHECK (Ensure index1 <= index2)
        if (index1 > index2) {
            int temp = index1;
            index1 = index2;
            index2 = temp;
        }
        
        // 4. REMOVAL (inclusive index1, exclusive index2)
        // If index1 == index2, the subList will be empty, and no removal occurs (correct behavior).
        if (index1 < index2) {
            // List.subList(fromIndex, toIndex) uses the range [fromIndex, toIndex)
            list.subList(index1, index2).clear();
        }

        // 5. RETURN MANIPULATED LIST
        return (ArrayList<Double>) list;
    }
}