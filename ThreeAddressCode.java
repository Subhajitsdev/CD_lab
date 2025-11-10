import java.util.Stack;

public class ThreeAddressCode {
   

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

    // generate TAC from postfix
    static void generateTAC(String postfix) {
        Stack<String> stack = new Stack<>();
        int tempCount = 1;

        for (char c : postfix.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                stack.push(String.valueOf(c));
            } else {
                String op2 = stack.pop();
                String op1 = stack.pop();
                String temp = "t" + tempCount++;
                System.out.println(temp + " = " + op1 + " " + c + " " + op2);
                stack.push(temp);
            }
        }
    }

    public static void main(String[] args) {
        String expression = "a+b*c+d";
        System.out.println("Expression: " + expression);

        String postfix = infixToPostfix(expression);
        System.out.println("Postfix: " + postfix);

        System.out.println("\nThree Address Code:");
        generateTAC(postfix);
    }
}
