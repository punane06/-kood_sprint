package sprint;

public class GCDRecursive {
    public int gcd(int a, int b) {
        //Error handeling for negative
        /* if (a < 0) {
            return -a;
        }
        if (b < 0) {
            return -b;
        } */
       a = Math.abs(a);
       b = Math.abs(b);
        //Base case - stop cindition for recursion
        if (a == 0 && b == 0) {
            return 0;
        }
        /* if (a == 0) {
            return b;
        } */
        if (b == 0) {
            return a;
        }
        //Recursive case - GCD(a, b) = GCD(b, a (modb))
        return gcd(b, a % b);
    }
}
