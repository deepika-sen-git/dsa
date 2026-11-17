// Declare and initialize an integer array

import java.util.Arrays;

public class ArrayBasics{

public static void main(String[] args){

    // int[] a1 = new int[10];
    int[] a1 = {5,6,7,9,8,8,10};

    // System.out.println(Arrays.toString(a1));
    // System.out.println(a1); Passing a1 directly into System.out.println(a1) prints a memory address like [I@15db9742 instead of the numbers

//     for (int i = 0; i < a1.length; i++) { //standard for-loop
//     System.out.println(a1[i]);
// }
a1[4] = 5;

for (int num : a1) { //Enhaced for each loop
    System.out.println(num);
}

    for (int i = a1.length-1; i >= 0; i--) { //standard for-loop, reverse order
    System.out.println(a1[i]);
}


}
}






// 1. Single-Dimensional Arrays (Arrays.toString())
// String[] items = {"Coffee", "Tea", "Chocolate"};
//         System.out.println(Arrays.toString(items)); 

// 2. Multi-Dimensional Arrays (Arrays.deepToString())
// int[][] matrix = { {1, 2}, {3, 4} };
//         System.out.println(Arrays.deepToString(matrix)); 

// 3. Custom Formatting (Loops and Streams)
// int[] numbers = {10, 20, 30};
// for (int num : numbers) {
//     System.out.print(num + " "); 
// }


// Arrays.stream(numbers).forEach(System.out::println);



// Option A: Declare and initialize together (Recommended)

// int[] a1 = {5, 6, 7, 9, 8, 8};

// Option B: Reassign on a separate line

// int[] a1 = new int[10];
// a1 = new int[]{5, 6, 7, 9, 8, 8};      (Note: Doing this replaces your 10-element array with a new 6-element array.)
