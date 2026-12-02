package java;

import java.util.Scanner;

// Why do we need wrapper classes?

// Because Java Collections such as ArrayList and HashMap work with objects rather than primitive types. 
// Java has 8 primitive data types. Each has a corresponding wrapper class.

// Primitive	Wrapper class
// byte	        Byte
// short	    Short
// int	        Integer
// long	        Long
// float	    Float
// double	    Double
// char	        Character
// boolean	    Boolean


// Important methods:
// Method	            Purpose
// Integer.parseInt()	String → int
// Double.parseDouble()	String → double
// Integer.valueOf()	String → Integer
// Integer.toString()	Integer → String
// Character.isDigit()	Check digit
// Character.isLetter()	Check letter
// Character.isUpperCase()	Check uppercase
// Character.isLowerCase()	Check lowercase
// Character.isWhitespace()	Check whitespace

// Problem: Take the following values as String input and convert them into their corresponding data types.
public class WrapperClass {
    Scanner sc = new Scanner(System.in);
    String text = sc.nextLine();
}
