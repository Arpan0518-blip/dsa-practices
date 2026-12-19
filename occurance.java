

//     public static int first = -1;
//     public static int last = -1;

//     public static void findOccurance(String str, int index, char element) {

//         // Base case
//         if (index == str.length()) {
//             System.out.println("First = " + first);
//             System.out.println("Last = " + last);
//             return;   // Stop recursion
//         }

//         char currChar = str.charAt(index);

//         if (currChar == element) {
//             if (first == -1) {
//                 first = index;
//             } else {
//                 last = index;
//             }
//         }

//         // Recursive call
//         findOccurance(str, index + 1, element);
//     }

//     public static void main(String[] args) {
//         String str = "abaacdaefaah";
//         findOccurance(str, 0, 'a');
//     }
// }



public class occurance{

    public static boolean isSorted (int arr[], int index) {
        if(index == arr.length-1){
            return true;

        }

        if(arr[index] <arr[index+1]){
            return isSorted(arr, index+1);


        }else {
            return false;
        }


 
        



        }
        public static void main(String[] args){
            int arr[]={1,3,5};
            System.out.println(isSorted(arr, 0));


        




    }
}