<<<<<<< HEAD
import java.util.*;

public class selectionsort {

    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = {7, 8, 3, 1, 2};

        // selection Sort

        for(int i=0; i<arr.length-1; i++){
            int smallest = i;
            for (int j =i+1; j<arr.length;j++){
                if(arr[smallest]>arr[j]){
                    smallest = j;

                }
                int temp = arr[smallest];
                arr[smallest] = arr[i];
                arr[i] = temp;

            }



        }
       
        printArray(arr);
    }
}
=======
public class selectionsort {
    static void sort(int arr [], int n ){

        for(int i = 0; i < n-1; i++){
            int min_idx = i;
            for(int j = i+1; j < n; j++){
               if(arr[j] < arr[min_idx]){
                min_idx = j;
               }

            }
            int temp = arr[i];
            arr[i] = arr[min_idx];
            arr[min_idx] = temp;


        }
    }
    public static void main(String[] args) {
        int [] arr = {5,4,2,1,3};
        selectionsort.sort(arr, arr.length);
        System.out.print("the sorted array is : ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
>>>>>>> d12a186f6b018428b4dcb1099f538e1c720c6172
