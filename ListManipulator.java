package sprint;

import java.util.List;

public class ListManipulator {

    public List<String> manipulateList(List<String> list) {
        
        // 1. HANDLE EDGE CASE (Empty or null list)
        // If the list is too small to remove or set elements (size < 1), we skip the first two steps.
        // If the list is empty, we must ensure it has at least one element for step 4 (set first element).
        if (list == null || list.isEmpty()) {
            
            // Add "last" (Skipping steps 1 and 2, jumping to step 3/4 logic)
            if (list == null) {
                // Should technically not happen with valid List implementations, but good practice.
                return null; 
            }
            
            list.add("last");       // Equivalent to step 3's action
            list.set(0, "first");   // Equivalent to step 4's action, as size is now 1
            return list;
        }


        // 2. Removes the last element from the list. (Step 1 from requirements)
        int lastIndexBeforeRemoval = list.size() - 1;
        list.remove(lastIndexBeforeRemoval);


        // 3. Sets the new last element of the list to the string: "The size of the list is " + size of the list. (Step 2)
        // Note: list.size() is calculated AFTER the removal in Step 2.
        int newLastIndex = list.size() - 1;
        String newContent = "The size of the list is " + list.size();
        
        // We must check if the list became empty after removal (e.g., if it started with size 1)
        if (list.isEmpty()) {
            // If the list is now empty, we cannot SET (index 0 doesn't exist yet).
            // We skip setting and move straight to ADDING "last".
            // The flow continues below at step 4.
        } else {
            list.set(newLastIndex, newContent);
        }

        // 4. Adds the string "last" to the end of the list. (Step 3)
        list.add("last");


        // 5. Sets the first element of the list to the string "first". (Step 4)
        // The list is guaranteed to have at least one element now because of the previous add() operation.
        list.set(0, "first");


        // 6. Returns the manipulated list. (Step 5)
        return list;
    }
}