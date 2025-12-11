package sprint;

public class Factorial {
    public int calculateFactorial(int n) {
        //Error handeling for negative
        if (n < 0) {
            return 0;
        }
        //Base case - stop cindition for recursion
        if (n == 0 || n == 1) {
            return 1;
        }
        //Recursive case - n! = n * (n - 1)!
        return n * calculateFactorial(n - 1);
    }
    
}
