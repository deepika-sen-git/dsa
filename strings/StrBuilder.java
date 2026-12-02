import java.util.Scanner;

// Important methods:
// Method	    Purpose
// append()	    Add at the end
// insert()	    Insert at an index
// delete()	    Delete a range
// replace()	Replace a range
// reverse()	Reverse characters
// charAt()	    Access a character
// setCharAt()	Update a character
// length()	    Get length
// toString()	Convert to String

// In Java, String is immutable, meaning once created, its content cannot be changed.

// StringBuilder is mutable, meaning you can modify the same object without creating a new String object for every modification.

public class StrBuilder {
    public static void main(String[] args) {
        // Problem: Take a string as input and reverse it using StringBuilder.
        Scanner sc = new Scanner(System.in);
        String text = sc.nextLine();
        StringBuilder s = new StringBuilder(text); 
        text = s.reverse().toString();
        System.out.println(text); 
//         Coller
// relloC

        // Bonus: Reverse the string without using the built-in reverse() method.
    }
}
