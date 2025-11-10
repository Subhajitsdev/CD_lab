import java.util.Scanner;
public class LALRParser {
static String input;
static int i = 0;
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter an expression: ");
input = sc.nextLine().trim();
sc.close();
S(); // Start symbol
if (i == input.length())
System.out.println("Parsing successful.");
else
System.out.println(" Parsing failed.");
}
static void S() {
E();
}static void E() {
T();
Eprime();
}static void Eprime() {
if (i < input.length() && input.charAt(i) == '+') {
i++;
T();
Eprime();
}
}static void T() {
F();
Tprime();
}static void Tprime() {
if (i < input.length() && input.charAt(i) == '*') {
i++;
F();
Tprime();
}
} static void F() {if (i < input.length() && input.charAt(i) == '(') {
i++;
E();
if (i < input.length() && input.charAt(i) == ')') {
i++;
} else {System.out.println("Error: Missing ')'");
}
} else if (i < input.length() &&
(Character.isLetter(input.charAt(i)))) {
i++; // identifier
} else {
System.out.println(" Error: Invalid identifier");
}
}
}