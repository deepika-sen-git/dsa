// Take array input from the user

import java.util.Scanner;

public class A2{

public static void main(String[] args){

int[] a1 = new int[10];
Scanner sc = new Scanner(System.in);
 System.out.print("Enter array size: ");
int arrSize = sc.nextInt();

int i = 0;
while( i<arrSize){
    System.out.print("Enter array element: ");
  a1[i] = sc.nextInt();
  i++;
}
sc.close(); // to prevent resource leaks.
for(int j: a1){
    System.out.print(j+ " ");
}
}
}
