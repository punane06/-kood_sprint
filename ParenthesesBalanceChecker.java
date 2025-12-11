package sprint;

public class ParenthesesBalanceChecker {
    public boolean isBalanced(String str) {
        if (str == null) {
            return false;
        }
        return checkBalance(str, 0, 0);
        /* String cleaned = str.toLowerCase();
        cleaned = cleaned.replaceAll("[^a-z0-9]", "");
        if (cleaned.isEmpty()) {
            return true;
        } */
    }

    private boolean checkBalance(String str, int index, int balance) {
        //base
        if (balance < 0) {
            return false;
        }
        if (index == str.length()) {
            return balance == 0;
        }
        char currentChar = str.charAt(index);
        //update balance
        if (currentChar == '(') {
            balance++;
        } else if(currentChar == ')') {
            balance--;
        }
        //recursive
        return checkBalance(str, index + 1, balance);
    }
}
