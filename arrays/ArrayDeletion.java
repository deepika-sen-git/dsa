// Delete first element

public class ArrayDeletion{
    public static void main(String[] args){
         int[] arr = {5,8,5,3,5,7,4,2,4,78,5};
        int[] arr1 = new int[arr.length-1];
        int[] arr2 = new int[arr.length-1];
        int[] arr3 = new int[arr.length-1];

        // Delete first element
        System.arraycopy(arr, 1, arr1, 0, arr.length-1);
              for(int i: arr1){
                System.out.print(i + " ");
                }
                 System.out.println("");

        // Delete last element
        System.arraycopy(arr, 0, arr2, 0, arr.length-1);
              for(int i: arr2){
                System.out.print(i + " ");
                }
                 System.out.println("");

        // Delete element at a given index
        int index = 5; 
        System.arraycopy(arr, 0, arr3, 0, index);
        System.arraycopy(arr, index+1, arr3, index, arr.length-index-1);
              for(int i: arr3){
                System.out.print(i + " ");
                }
                 System.out.println("");

    // Delete all occurrences of a value
        
    }
}