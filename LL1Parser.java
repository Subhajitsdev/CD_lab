import java.util.*;
public class LL1Parser {
private static String input;
private static int i = 0;
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter expression: ");
input = sc.nextLine();
input = input + "$"; // End marker
E(); // Start symbol
if (input.charAt(i) == '$')System.out.println("Parsing Successful!");
else
System.out.println("Parsing Failed!");
}
// E → T E'
private static void E() {
T();
Eprime();
}
// E' → + T E' | ε
private static void Eprime() {
if (input.charAt(i) == '+') {
i++;
T();
Eprime();
}}
// T → F T'
private static void T() {
F();
Tprime();
}
// T' → * F T' | ε
private static void Tprime() {
if (input.charAt(i) == '*') {i++;
F();
Tprime();
}
}
// F → (E) | id
private static void F() {
if (input.charAt(i) == '(') {
i++;
E();
if (input.charAt(i) == ')')
i++;
else
error("Missing closing parenthesis ')'");
} else if (Character.isLetter(input.charAt(i))) {
i++;
} else {
error("Invalid identifier");
}
}
private static void error(String msg) {
System.out.println("Error: " + msg);
System.exit(0);
}
}