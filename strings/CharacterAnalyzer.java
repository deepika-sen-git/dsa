import java.util.Scanner;
// Problem: Given a string, count:
// - Uppercase letters.
// - Lowercase letters.
// - Digits.
// - Whitespace characters.
// - Special characters.

// Important methods:
// Method	Purpose
// Integer.parseInt()	String → int
// Double.parseDouble()	String → double
// Integer.valueOf()	String → Integer
// Integer.toString()	Integer → String
// Character.isDigit()	Check digit
// Character.isLetter()	Check letter
// Character.isUpperCase()	Check uppercase
// Character.isLowerCase()	Check lowercase
// Character.isWhitespace()	Check whitespace

public class CharacterAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        // StringBuilder str = new StringBuilder(text);
        int uc = 0;
        int lc = 0;
        int spc = 0;
        int ws = 0;
        int d = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isDigit(c))
                d++;
            if (Character.isUpperCase(c))
                uc++;
            if (Character.isLowerCase(c))
                lc++;
            if (Character.isWhitespace(c))
                ws++;
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c))
                spc++;
        }
        System.out.println("Uppercase: " + uc);
        System.out.println("Lowercase: " + lc);
        System.out.println("Digits: " + d);
        System.out.println("Whitespace: " + ws);
        System.out.println("Special characters: " + spc);
        // Hello Java 123!
        // Uppercase: 2
        // Lowercase: 7
        // Digits: 3
        // Whitespace: 2
        // Special characters: 1
    }
}
