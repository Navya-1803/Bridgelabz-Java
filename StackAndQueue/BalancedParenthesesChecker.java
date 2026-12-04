import java.util.Stack;

/*
 * Scenario: Balanced Parentheses Checker
 *
 * A software company wants to validate mathematical expressions.
 *
 * Requirements:
 * 1. Accept an expression as a String.
 * 2. Use Stack to store opening brackets.
 * 3. Push opening brackets onto the stack.
 * 4. Check matching brackets when closing brackets appear.
 * 5. Return true if all brackets are balanced.
 * 6. Otherwise, return false.
 */

public class BalancedParenthesesChecker {

    static boolean isBalanced(String expression) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);

            // Push opening brackets.
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }

            // Process closing brackets.
            else if (ch == ')' || ch == '}' || ch == ']') {

                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                // Check whether opening and closing brackets match.
                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {

                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {

        String expression1 = "{[()]}";
        String expression2 = "{[(])}";
        String expression3 = "((()))";

        System.out.println(expression1 + " : " +
                (isBalanced(expression1) ? "Balanced" : "Not Balanced"));

        System.out.println(expression2 + " : " +
                (isBalanced(expression2) ? "Balanced" : "Not Balanced"));

        System.out.println(expression3 + " : " +
                (isBalanced(expression3) ? "Balanced" : "Not Balanced"));
    }
}