import java.util.HashSet;

public class UndeclaredVarCheck {

    static HashSet<String> declaredvars = new HashSet<>();

    static boolean isIdentChar(char c) {
        return Character.isLetterOrDigit(c) || c == '_';
    }

    static void addDecl(String name) {
        if (!declaredvars.contains(name)) {
            declaredvars.add(name);
            System.out.println("Declared '" + name + "'");
        }
    }

    public static void main(String args[]) {

        // HARD-CODED INPUT CODE BLOCK
        String code = """
            int a, b;
            a = 5;
            c = a + b;
            float x;
            x = 3.14;
            y = x + a;
        """;

        String[] lines = code.split("\\n");

        System.out.println("Processing hardcoded code...\n");

        for (String line : lines) {
            line = line.trim();

            if(line.isEmpty())
                continue;

            // Check declarations
            if (line.startsWith("int") || line.startsWith("float") ||
                line.startsWith("double") || line.startsWith("char")) 
            {
                String parts[] = line.split("\\s+");
                if(parts.length >= 2) {
                    String names = parts[1];
                    if(names.endsWith(";")) {
                        names = names.substring(0, names.length() - 1);
                    }
                    String vars[] = names.split(",");
                    for(String name : vars) {
                        addDecl(name.trim());
                    }
                }
            }
            else {
                // Scan identifiers
                int i = 0;
                while(i < line.length()) {
                    char c = line.charAt(i);
                    if(Character.isLetter(c) || c == '_') {
                        int start = i;
                        while(i < line.length() && isIdentChar(line.charAt(i))) {
                            i++;
                        }
                        String temp = line.substring(start,i);

                        if(!declaredvars.contains(temp)) {
                            System.out.println("Undeclared use: " + temp);
                        }
                    } else {
                        i++;
                    }
                }
            }
        }
    }
}
