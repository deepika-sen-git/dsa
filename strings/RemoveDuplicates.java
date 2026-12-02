import java.util.Scanner;

public class RemoveDuplicates {
    // Problem: Given a string, remove duplicate characters while preserving the first occurrence of each character.
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
    String text = sc.nextLine();
    StringBuilder result = new StringBuilder();
    for(int i=0; i<text.length(); i++){
        // if(!result.indexOf(text.charAt(i))){
        char ch = text.charAt(i);
        if(result.indexOf(String.valueOf(ch)) == -1){
            result.append(ch);
        }
    }
    System.out.println(result);
// DuplicateCharacters
// DuplicateChrs
// programming
// progamin
// banana
// ban
    }
   
}
