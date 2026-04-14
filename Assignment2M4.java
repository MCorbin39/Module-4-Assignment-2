import java.io.*;
import java.util.*;

public class CountKeywords {

    public static void main(String[] args) throws Exception {
        // Check command-line argument
        if (args.length != 1) {
            System.out.println("Usage: java CountKeywords <JavaSourceFile>");
            System.exit(1);
        }

        File file = new File(args[0]);

        if (!file.exists()) {
            System.out.println("File " + args[0] + " does not exist");
            System.exit(2);
        }

        System.out.println("The number of keywords in " + args[0] +
                " is " + countKeywords(file));
    }

    public static int countKeywords(File file) throws Exception {

        String[] keywordString = {
                "abstract", "assert", "boolean", "break", "byte",
                "case", "catch", "char", "class", "const",
                "continue", "default", "do", "double", "else",
                "enum", "extends", "final", "finally", "float",
                "for", "goto", "if", "implements", "import",
                "instanceof", "int", "interface", "long", "native",
                "new", "package", "private", "protected", "public",
                "return", "short", "static", "strictfp", "super",
                "switch", "synchronized", "this", "throw", "throws",
                "transient", "try", "void", "volatile", "while",
                "true", "false", "null"
        };

        Set<String> keywordSet = new HashSet<>(Arrays.asList(keywordString));
        int count = 0;

        Scanner input = new Scanner(file);

        boolean inBlockComment = false;

        while (input.hasNextLine()) {
            String line = input.nextLine().trim();

            // Handle block comments /* ... */
            if (inBlockComment) {
                if (line.contains("*/")) {
                    inBlockComment = false;
                    line = line.substring(line.indexOf("*/") + 2);
                } else {
                    continue;
                }
            }

            // Remove line comments //
            if (line.contains("//")) {
                line = line.substring(0, line.indexOf("//"));
            }

            // Handle start of block comment
            if (line.contains("/*")) {
                inBlockComment = true;
                line = line.substring(0, line.indexOf("/*"));
            }

            // Remove strings "..."
            line = removeStrings(line);

            // Split words
            String[] words = line.split("\\W+");

            for (String word : words) {
                if (keywordSet.contains(word)) {
                    count++;
                }
            }
        }

        return count;
    }

    // Helper method to remove string literals
    public static String removeStrings(String line) {
        StringBuilder result = new StringBuilder();
        boolean inString = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == '"') {
                inString = !inString;
                continue;
            }

            if (!inString) {
                result.append(ch);
            }
        }

        return result.toString();
    }
}