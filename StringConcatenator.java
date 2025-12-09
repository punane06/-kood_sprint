package sprint;

public class StringConcatenator {
    
    /**
     * Concatenates a variable number of String arguments into a single String.
     * Uses StringBuilder for efficient concatenation.
     */
    public String concatenate(String... strings) {
        
        // 1. Initialize StringBuilder. This is crucial for efficient concatenation in a loop.
        StringBuilder resultBuilder = new StringBuilder();
        
        // 2. Iterate through the variable arguments (which are treated as a String array).
        for (String s : strings) {
            
            // 3. Append the current string to the builder. 
            // We check for null to avoid NullPointerException, though often Varargs are assumed non-null.
            if (s != null) {
                resultBuilder.append(s);
            }
        }
        
        // 4. Return the final concatenated result by converting the StringBuilder to an immutable String.
        return resultBuilder.toString();
    }
}