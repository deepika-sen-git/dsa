// B. Searching and indexing

public class ArraySearching{

    public static void main(String[] args){
        // Search an element using linear search
        int[] arr = {5,8,5,3,5,7,4,2,4,78, 5};
        // int search = 7;
        // int foundAt = -1;
        // for (int i = 0; i < arr.length; i++){
        //     if(arr[i] == search){
        //         foundAt = i;
        //         break;
        //     }
        // }
        // if(foundAt<0){
        //     System.out.println("Not Found");
        // }
        // else{
        //       System.out.println("Found At " +  foundAt + " index");
        // }

        // Find all occurrences of an element
        // Count occurrences of an element
    int search = 5;
        // int foundAt = -1;
        int count = 0;
        for (int i = 0; i < arr.length; i++){
            if(arr[i] == search){
                // foundAt = i;
                count++;
                 System.out.println("Found At " +  i + " index");
            }
        }
        if(count==0){
            System.out.println("Not Found");
        }
        else{
            System.out.println("Search element is Found " +  count + " times");
        }
    }
}