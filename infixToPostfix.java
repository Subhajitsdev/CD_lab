import java.util.Stack;

class Node {
    char value;
    Node left, right;

    Node(char value) {
        this.value = value;
        this.left = this.right = null;
    }
}

public class infixToPostfix {

    static boolean isOperator(char c) {
        return (c == '+' || c == '-' || c == '*' || c == '/' || c == '=');
    }

    // function to return precedence of operators
    static int precedence(char c) {
        switch (c) {
            case '=': return 1;
            case '+':
            case '-': return 2;
            case '*':
            case '/': return 3;
        }
        return -1;
    }

    static String infixToPostfix(String exp) {
        Stack<Character> stack = new Stack<>();
        StringBuilder result = new StringBuilder();

        for (char c : exp.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                result.append(c);
            }
            else if (c == '(') {
                stack.push(c);
            }
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(')
                    result.append(stack.pop());
                stack.pop();
            }
            else if (isOperator(c)) {
                while (!stack.isEmpty() && precedence(c) <= precedence(stack.peek()))
                    result.append(stack.pop());
                stack.push(c);
            }
        }
        while (!stack.isEmpty())
            result.append(stack.pop());

        return result.toString();
    }

    public static void main(String[] args) {
        String expression = "(a-b)*(c+d)+(a-b)";
        System.out.println("Infix Expression: " + expression);

        String postfix = infixToPostfix(expression);
        System.out.println("Postfix Expression: " + postfix);

       
    }
}
