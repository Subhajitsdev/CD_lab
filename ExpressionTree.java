import java.util.*;
class Node {
    char value;
    Node left, right;

    Node(char value) {
        this.value = value;
        this.left = this.right = null;
    }
}

public class ExpressionTree {

    // function to check if character is an operator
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

    // convert infix expression to postfix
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

    // build expression tree from postfix
    static Node constructTree(String postfix) {
        Stack<Node> st = new Stack<>();
        for (char c : postfix.toCharArray()) {
            Node node = new Node(c);
            if (isOperator(c)) {
                node.right = st.pop();
                node.left = st.pop();
            }
            st.push(node);
        }
        return st.peek();
    }

    // inorder traversal (prints original expression)
    static void inorder(Node root) {
        if (root != null) {
            if (isOperator(root.value)) System.out.print("(");
            inorder(root.left);
            System.out.print(root.value);
            inorder(root.right);
            if (isOperator(root.value)) System.out.print(")");
        }
    }

    public static void main(String[] args) {
        String expression = "x=(a+b*c)/(a-b*c)";
        System.out.println("Infix Expression: " + expression);

        String postfix = infixToPostfix(expression);
        System.out.println("Postfix Expression: " + postfix);

        Node root = constructTree(postfix);

        System.out.print("Reconstructed Expression from Parse Tree: ");
        inorder(root);
        System.out.println();
    }
}
