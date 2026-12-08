import java.util.Stack;
import java.util.*;

public class BalancedParenthesis {

    public static boolean isMatching(char OpeningBracket, char ClosingBracket) {
        if (OpeningBracket == '{' && ClosingBracket == '}') {
            return true;
        }
        if (OpeningBracket == '[' && ClosingBracket == ']') {
            return true;
        }
        if (OpeningBracket == '(' && ClosingBracket == ')') {
            return true;
        }
        return false;
    }

    public static boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            if (expression.charAt(i) == '{' || expression.charAt(i) == '[' || expression.charAt(i) == '(') {
                stack.push(expression.charAt(i));
            }
            else {
                if (stack.empty())
                    return false;
                if (!isMatching(stack.pop(), expression.charAt(i))) {
                    return false;
                }
            }

        }
        if(stack.empty())
            return true;
        return false;
    }

    public static void main(String[] args) {
        String expression1 = "[[({})]]";
        String expression2 = "[[))";

        System.out.println(isBalanced(expression1));
        System.out.println(isBalanced(expression2));
    }
}
