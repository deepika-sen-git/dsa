// Insert element at the beginning

public class ArrayInsertion{
    public static void main(String[] args){
                int[] arr = {5,8,5,3,5,7,4,2,4,78, 5};
                int[] arr2 = new int[arr.length+1];
                // for(int i=0; i<arr.length; i++){
                //     arr2[i+1] = arr[i];
                // }

                     // Copy all elements starting from source index 1
        // Place them into destination starting at index 1
        System.arraycopy(arr, 0, arr2, 1, arr.length);

                int eleToInsert = 453;
                arr2[0] = eleToInsert;
                for(int i: arr2){
                System.out.print(i + " ");
                }
                System.out.println("");

                // Insert element at the end
                 int[] arr3 = new int[arr.length+1];
                 arr3[arr.length] = eleToInsert;
                 System.arraycopy(arr, 0, arr3, 0, arr.length); // System.arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
                
                for(int i: arr3){
                System.out.print(i + " ");
                }
                 System.out.println("");

                // Insert element at a given index
                int index = 10;
                
                int[] arr4 = new int[arr.length+1];
                System.arraycopy(arr, 0, arr4, 0, index); // System.arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
                arr4[index] = eleToInsert;
                System.arraycopy(arr, index, arr4, index+1, arr.length-index); // System.arraycopy(Object src, int srcPos, Object dest, int destPos, int length)
                
                
                for(int i: arr4){
                System.out.print(i + " ");
                }
    }
}