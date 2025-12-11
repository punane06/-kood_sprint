package sprint;

public class Fibonacci {
    public int calculateFibonacci(int n) {
        //Error handeling for negative
        if (n < 0) {
            return -1;
        }
        //Base case - stop cindition for recursion
        if (n == 0 || n == 1) {
            return n;
        }
        //Recursive case - F(n) = F(n-1) + (n - 2)!
        return calculateFibonacci(n -1) + calculateFibonacci(n - 2);
    }
    
}
