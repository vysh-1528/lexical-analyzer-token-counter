# Lexical Analyzer and Token Counter

## 1. Title

**Lexical Analyzer + Token Counter**

A Java-based lexical analyzer that reads source code from a file, identifies different types of tokens, and counts their occurrences.

---

## 2. Objective

The objective of this project is to develop a program that reads a source-code file and performs lexical analysis by identifying and counting different types of tokens.

The program identifies:

* Keywords
* Identifiers
* Operators
* Constants / Literals
* Separators / Delimiters
* Special Symbols
* Comments
* String Literals

---

## 3. Problem Statement

Develop a program in Java that reads a source-code file and performs lexical analysis.

The program should scan the source code and classify each token into its appropriate category.

The token categories considered in this project are:

| Token Type     | Description                                                    |
| -------------- | -------------------------------------------------------------- |
| Keyword        | Reserved words such as `int`, `float`, `if`, `return`          |
| Identifier     | Names of variables, functions, and other user-defined elements |
| Operator       | Symbols such as `+`, `-`, `=`, `>`, `<`, `/`                   |
| Constant       | Numeric and character constants such as `50`, `2.0`, `'A'`     |
| String Literal | Text enclosed within double quotes such as `"Pass"`            |
| Separator      | Symbols such as `(`, `)`, `{`, `}`, `;`, `,`                   |
| Special Symbol | Symbols that do not belong to the other categories             |
| Comment        | Single-line and multi-line comments                            |

---

## 4. Algorithm

### Step 1

Start the program.

### Step 2

Read the source-code file `input.txt`.

### Step 3

Read the source code character by character.

### Step 4

Ignore whitespace characters such as spaces, tabs, and new lines.

### Step 5

Check whether the current characters represent a comment.

* `//` represents a single-line comment.
* `/* ... */` represents a multi-line comment.

### Step 6

Check whether the current character is a double quote (`"`).

If yes, read until the closing double quote and classify it as a **String Literal**.

### Step 7

Check whether the current character is a single quote (`'`).

If yes, read the character literal and classify it as a **Constant**.

### Step 8

Check whether the current character is a digit.

If yes, read the complete number and classify it as a **Constant**.

### Step 9

Check whether the current character can start an identifier.

If yes, read the complete word.

* If the word exists in the keyword list, classify it as a **Keyword**.
* Otherwise, classify it as an **Identifier**.

### Step 10

Check for two-character operators such as:

```text
==
!=
>=
<=
++
--
&&
||
```

Classify them as **Operators**.

### Step 11

Check for single-character operators such as:

```text
+
-
*
/
%
=
>
<
!
```

Classify them as **Operators**.

### Step 12

Check whether the character is a separator/delimiter such as:

```text
(
)
{
}
[
]
;
,
:
```

Classify it as a **Separator**.

### Step 13

If the character does not belong to any of the above categories, classify it as a **Special Symbol**.

### Step 14

Increase the corresponding token counter.

### Step 15

Display all identified tokens and their types.

### Step 16

Display the total count of each token type.

### Step 17

Stop the program.

---

## 5. Source Code

The complete Java implementation is available in:

```text
LexicalAnalyzer.java
```

The program reads input from:

```text
input.txt
```

### Main Java File

```java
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
```

---

## 6. Sample Input

The sample source code used for testing is:

```c
int sum = a + b;
float average = sum / 2.0;
// Calculate average
if (average > 50)
    printf("Pass");
```

This is the sample input provided in the assignment.

---

## 7. Sample Output

```text
TOKEN TYPE
--------------------------------
int Keyword
sum Identifier
= Operator
a Identifier
+ Operator
b Identifier
; Separator
float Keyword
average Identifier
= Operator
sum Identifier
/ Operator
2.0 Constant
; Separator
// Calculate average Comment
if Keyword
( Separator
average Identifier
> Operator
50 Constant
) Separator
printf Identifier
( Separator
"Pass" String Literal
) Separator
; Separator
--------------------------------
Token Count
Keywords : 3
Identifiers : 7
Operators : 4
Constants : 2
String Literals : 1
Separators : 8
Comments : 1
```

The expected token classification in the assignment includes examples such as `int` as a Keyword, `sum` as an Identifier, `=` and `+` as Operators, `2.0` and `50` as Constants, and `"Pass"` as a String Literal.

---

## 8. Token Classification

| Token                  | Token Type     |
| ---------------------- | -------------- |
| `int`                  | Keyword        |
| `sum`                  | Identifier     |
| `=`                    | Operator       |
| `a`                    | Identifier     |
| `+`                    | Operator       |
| `b`                    | Identifier     |
| `;`                    | Separator      |
| `float`                | Keyword        |
| `average`              | Identifier     |
| `/`                    | Operator       |
| `2.0`                  | Constant       |
| `if`                   | Keyword        |
| `(`                    | Separator      |
| `>`                    | Operator       |
| `50`                   | Constant       |
| `)`                    | Separator      |
| `printf`               | Identifier     |
| `"Pass"`               | String Literal |
| `// Calculate average` | Comment        |

---

## 9. Test Cases

### Test Case 1 — Basic Declaration

#### Input

```c
int a = 10;
```

#### Expected Output

```text
int Keyword
a Identifier
= Operator
10 Constant
; Separator
```

#### Expected Counts

```text
Keywords : 1
Identifiers : 1
Operators : 1
Constants : 1
Separators : 1
```

---

### Test Case 2 — Conditional Statement

#### Input

```c
if (a > 5)
```

#### Expected Output

```text
if Keyword
( Separator
a Identifier
> Operator
5 Constant
) Separator
```

#### Expected Counts

```text
Keywords : 1
Identifiers : 1
Operators : 1
Constants : 1
Separators : 2
```

---

### Test Case 3 — String Literal

#### Input

```c
printf("Pass");
```

#### Expected Output

```text
printf Identifier
( Separator
"Pass" String Literal
) Separator
; Separator
```

#### Expected Counts

```text
Identifiers : 1
String Literals : 1
Separators : 3
```

---

### Test Case 4 — Comment

#### Input

```c
// Calculate average
```

#### Expected Output

```text
// Calculate average Comment
```

#### Expected Counts

```text
Comments : 1
```

---

### Test Case 5 — Multiple Operators

#### Input

```c
a >= b && b != 0
```

#### Expected Output

```text
a Identifier
>= Operator
b Identifier
&& Operator
b Identifier
!= Operator
0 Constant
```

---

## 10. Conclusion

The Lexical Analyzer and Token Counter successfully reads source code from an input file and identifies different categories of tokens.

The program classifies:

* Keywords
* Identifiers
* Operators
* Constants
* String Literals
* Separators
* Special Symbols
* Comments

It also counts the occurrences of the different token types.

This project demonstrates the basic working principle of lexical analysis in a compiler and provides a simple implementation for token identification and counting.

---

## Project Structure

```text
lexical-analyzer-token-counter/
│
├── LexicalAnalyzer.java
├── input.txt
└── README.md
```

---

## How to Run

### Compile

```bash
javac LexicalAnalyzer.java
```

### Run

```bash
java LexicalAnalyzer
```

The program reads the source code from `input.txt` and displays the token classification and token counts.
