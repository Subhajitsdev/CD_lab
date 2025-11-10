
public class ValidIdentifier {
    public static boolean isKeyword(String s) {
        String[] keywords = {"abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class", "const", "continue", "default", "do", "double","else", "enum", "extends", "final", "finally", "float", "for","goto", "if", "implements", "import", "instanceof", "int", "interface", "long", "native", "new", "package", "private", "protected", "public", "return", "short", "static", "strictfp","super", "switch", "synchronized", "this", "throw", "throws", "transient", "try", "void", "volatile", "while" 
};
for(String keyword : keywords) {
            if(s.equals(keyword)) {
                return true;
            }
        }
        return false;
    }  
    public static boolean isValidIdentifier(String s) {

        if(s == null || s.length() == 0 || isKeyword(s)) {
            return false;
        }
        char firstChar = s.charAt(0);
        if(!Character.isLetter(firstChar) && firstChar != '_') {
            return false;
        }
        for(int i = 1; i < s.length(); i++) {
            char c = s.charAt(i);
            if(!Character.isLetterOrDigit(c) && c != '_') {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        String[] testIdentifiers = {
            "validIdentifier", "_valid123", "2invalid", "invalid-char!", "class", ""
        };

        for(String id : testIdentifiers) {
            if(isValidIdentifier(id)) {
                System.out.println(id + " is a valid identifier.");
            } else {
                System.out.println(id + " is not a valid identifier.");
            }
        }
    }
}
