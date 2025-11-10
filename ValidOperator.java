import java.util.Scanner;
public class ValidOperator {
    public static boolean isValidOperator(String operator) {
        String valid_operators[] = {"+", "-", "*", "/", "%",
         "++", "--", "+=", "-=", "*=", "/=", "%=",
         "==", "!=", ">", "<", ">=", "<=",
         "&&", "||", "!", "&", "|", "^", "~",
         "<<", ">>", ">>>"};
        for (String op : valid_operators) {
            if (op.equals(operator)) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an operator to validate: ");
        String inputOperator = sc.nextLine();
        if (isValidOperator(inputOperator)) {
            System.out.println(inputOperator + " is a valid operator.");
        } else {
            System.out.println(inputOperator + " is not a valid operator.");
        }
        sc.close();
    }    
}
