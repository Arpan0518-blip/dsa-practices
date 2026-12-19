
import java.util.Scanner;


//     public static void main(String[] args) {
//         int []  marks = new int[3];  // int marks[] = new int[3];  aise bhi likh skte h 
//         marks[0] = 97;
//         marks[1] = 98;
//         marks[2] = 99;
//         // System.out.println(marks[0]);
//         // System.out.println(marks[1]);
//         // System.out.println(marks[2]);
//         for (int i = 0; i < 3; i++) {
//             System.out.println(marks[i]);
            
//         }
 
         
         

//     }
// }


// question 1 - Take an array as input from the user.
//  Search for a given number x and print the index at which ot occurs.

// public class Arrays{

//     public static void main(String[] args) {
        
//         Scanner sc = new Scanner(System.in);
//         int size = sc.nextInt();    // array ka k kitna size hoga , user se lene ke liye
        

//         // array bna rhe h,  int numbers[] -- integer array declare kr rha h 
//         // new int[size] -- memory allocate kr rhe h isse hm 

//         int numbers[] = new int[size];   
//         // ye wala for loop input dene ke liye
//         for (int i = 0; i < size; i++) {
//             numbers[i]= sc.nextInt();
            
//         }
//         int x = sc.nextInt();

//         // ye wala output dene ke liye 

//         for (int i = 0; i < numbers.length; i++) {    //numbers.length -- array ka actual size 
//             if (numbers[i]== x) {
//                 System.out.println("x found at index : " + i);
//             }
            
//         }
//     }
// }

// 2D- ARRAY --------------

// public class TwoDArrays{

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int rows = sc.nextInt();
//         int columns  = sc.nextInt();
//         int numbers[] [] = new int[rows] [columns ];

//         //  yha kitne rows or column  print krna h wo input denge 
//         for (int i = 0; i < rows; i++) {    // rows ke liye ye line
//             for (int j = 0; j < columns; j++) {   // columns ke liye ye line
//                 numbers [i] [j] =  sc.nextInt();   
                
//             }
//         }

//         // or yha ek ek row or column me jake value denge output ke liye, input me denge row and colmn ki value whi op me aayega
//          for (int i = 0; i < rows; i++) {
//             for (int j = 0; j < columns; j++) {
//                 System.out.print(numbers[i][j]+ " ");
                
//             }
//             System.out.println();
//         }




        
//     }


// }






//  question number 1 ---
//  take a matrix as input from the user. Search for a given number x and print the indices at which it occurs.



public class TwoDArrays{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int columns  = sc.nextInt();
        int numbers[] [] = new int[rows] [columns ];

        //  yha kitne rows or column  print krna h wo input denge 
        for (int i = 0; i < rows; i++) {    // rows ke liye ye line
            for (int j = 0; j < columns; j++) {   // columns ke liye ye line
                numbers [i] [j] =  sc.nextInt();   
                
            }
        }

        int x = sc.nextInt();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {

                if (numbers[i] [j]==x) {
                    System.out.println("x found at location (" + i +", "+ j +") ");
                    
                }

                
            }
            
        }
    }
}