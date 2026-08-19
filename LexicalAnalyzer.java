import java.io.*;
import java.util.*;

public class LexicalAnalyzer {

    static Set<String> keywords = new HashSet<>(Arrays.asList(
        "int", "float", "double", "char", "boolean",
        "if", "else", "for", "while", "do",
        "return", "void", "public", "private",
        "static", "class", "new", "true", "false"
    ));

    static Set<Character> operators = new HashSet<>(Arrays.asList(
        '+', '-', '*', '/', '%', '=', '>', '<', '!'
    ));

    static Set<Character> separators = new HashSet<>(Arrays.asList(
        '(', ')', '{', '}', '[', ']', ';', ',', ':'
    ));

    static boolean isIdentifierStart(char c) {
        return Character.isLetter(c) || c == '_';
    }

    static boolean isIdentifierPart(char c) {
        return Character.isLetterOrDigit(c) || c == '_';
    }

    public static void main(String[] args) {

        String fileName = "input.txt";

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader(fileName)
            );

            StringBuilder source = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                source.append(line).append("\n");
            }

            reader.close();

            analyze(source.toString());

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    static void analyze(String code) {

        int i = 0;

        int keywordCount = 0;
        int identifierCount = 0;
        int operatorCount = 0;
        int constantCount = 0;
        int stringLiteralCount = 0;
        int separatorCount = 0;
        int commentCount = 0;

        System.out.println("TOKEN TYPE");
        System.out.println("--------------------------------");

        while (i < code.length()) {

            char ch = code.charAt(i);

            // Ignore whitespace
            if (Character.isWhitespace(ch)) {
                i++;
                continue;
            }

            // Single-line comment
            if (ch == '/' && i + 1 < code.length()
                    && code.charAt(i + 1) == '/') {

                int start = i;

                while (i < code.length() && code.charAt(i) != '\n') {
                    i++;
                }

                System.out.println(code.substring(start, i)
                        + " Comment");

                commentCount++;
                continue;
            }

            // Multi-line comment
            if (ch == '/' && i + 1 < code.length()
                    && code.charAt(i + 1) == '*') {

                int start = i;
                i += 2;

                while (i + 1 < code.length()
                        && !(code.charAt(i) == '*'
                        && code.charAt(i + 1) == '/')) {
                    i++;
                }

                i += 2;

                System.out.println(code.substring(start, i)
                        + " Comment");

                commentCount++;
                continue;
            }

            // String literal
            if (ch == '"') {

                int start = i;
                i++;

                while (i < code.length() && code.charAt(i) != '"') {
                    i++;
                }

                i++;

                System.out.println(code.substring(start, i)
                        + " String Literal");

                stringLiteralCount++;
                continue;
            }

            // Character literal
            if (ch == '\'') {

                int start = i;
                i++;

                while (i < code.length() && code.charAt(i) != '\'') {
                    i++;
                }

                i++;

                System.out.println(code.substring(start, i)
                        + " Constant");

                constantCount++;
                continue;
            }

            // Number constant
            if (Character.isDigit(ch)) {

                int start = i;

                while (i < code.length()
                        && (Character.isDigit(code.charAt(i))
                        || code.charAt(i) == '.')) {
                    i++;
                }

                System.out.println(code.substring(start, i)
                        + " Constant");

                constantCount++;
                continue;
            }

            // Identifier or keyword
            if (isIdentifierStart(ch)) {

                int start = i;

                while (i < code.length()
                        && isIdentifierPart(code.charAt(i))) {
                    i++;
                }

                String word = code.substring(start, i);

                if (keywords.contains(word)) {

                    System.out.println(word + " Keyword");
                    keywordCount++;

                } else {

                    System.out.println(word + " Identifier");
                    identifierCount++;
                }

                continue;
            }

            // Two-character operators
            if (i + 1 < code.length()) {

                String twoChar = code.substring(i, i + 2);

                if (twoChar.equals("==")
                        || twoChar.equals("!=")
                        || twoChar.equals(">=")
                        || twoChar.equals("<=")
                        || twoChar.equals("++")
                        || twoChar.equals("--")
                        || twoChar.equals("&&")
                        || twoChar.equals("||")) {

                    System.out.println(twoChar + " Operator");

                    operatorCount++;
                    i += 2;
                    continue;
                }
            }

            // Single-character operator
            if (operators.contains(ch)) {

                System.out.println(ch + " Operator");

                operatorCount++;
                i++;
                continue;
            }

            // Separator
            if (separators.contains(ch)) {

                System.out.println(ch + " Separator");

                separatorCount++;
                i++;
                continue;
            }

            // Special symbol
            System.out.println(ch + " Special Symbol");
            i++;
        }

        System.out.println("--------------------------------");

        System.out.println("Token Count");
        System.out.println("Keywords : " + keywordCount);
        System.out.println("Identifiers : " + identifierCount);
        System.out.println("Operators : " + operatorCount);
        System.out.println("Constants : " + constantCount);
        System.out.println("String Literals : " + stringLiteralCount);
        System.out.println("Separators : " + separatorCount);
        System.out.println("Comments : " + commentCount);
    }
}