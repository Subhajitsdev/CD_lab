public class DataTypeCheck {

    static boolean isValid(String type, String value) {
        switch(type) {

            case "int":
                return value.matches("-?\\d+");

            case "float":
                return value.matches("-?\\d+\\.\\d+f");

            case "double":
                return value.matches("-?\\d+\\.\\d+");

            case "char":
                return value.matches("'[a-zA-Z]'");

            case "boolean":
                return value.equals("true") || value.equals("false");

            case "String":
                return value.matches("\".*\"");

            default:
                return false;
        }
    }

    public static void main(String[] args) {

        String[] code = {
            "int a = 10;",
            "float b = 12.45f;",
            "double c = 34.67;",
            "char d = 'a';",
            "boolean flag = true;",
            "String name = \"John\";",
            "int x = 3.14;"   // INVALID
        };

        for(String line : code) {

            System.out.println("Checking: " + line);

            line = line.replace(";", "").trim();

            String[] sides = line.split("=");
            String left = sides[0].trim();
            String value = sides[1].trim();

            String[] leftParts = left.split("\\s+");
            String type = leftParts[0];
            String var = leftParts[1];

            System.out.println("Type: " + type + ", Variable: " + var + ", Value: " + value);

            if(isValid(type, value)) {
                System.out.println("VALID: Value matches datatype.\n");
            } else {
                System.out.println("INVALID: Value does NOT match datatype.\n");
            }
        }
    }
}