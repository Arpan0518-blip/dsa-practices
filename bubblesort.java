<<<<<<< HEAD
import java.util.*;

public class bubblesort {

    public static void printArray(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        int arr[] = {7, 8, 3, 1, 2};

        // Bubble Sort
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {

                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        printArray(arr);
    }
}
=======
public class bubblesort {

    static void increasing(int [] arr, int n){

        for(int i = 0; i < n-1; i++){

            for(int j = 0; j < n-i-1; j++){
                if(arr[j]> arr[j+1]){

                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
            }
            }
        }
    }
    public static void main(String[] args) {
        int [] arr = {5 ,4,7,3,2,1,8};
        bubblesort.increasing(arr, arr.length);
        System.out.println("the sorted array is: ");

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");

        }
        
    }
}
>>>>>>> d12a186f6b018428b4dcb1099f538e1c720c6172
