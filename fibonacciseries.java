
import java.util.Scanner;


//     public static void printmyname(String name){
//         System.out.println(name);
//         return;
      
        
//     }
//    public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     String name = sc.next();

//     printmyname(name);
    
    
//    }
// }


// question 1- make a function to add 2 numbers and return the sum.


// public class Function {

//     public static int calculatesum(int a, int b){

//         int sum = a+b;
//         return sum;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner (System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();

//         int sum = calculatesum(a, b);
//         System.out.println("sum of two numbers is : "+sum);

//     }
// }


// question 2- make a function to multiply  numbers and return the product.

// public class Function {

//     public static int calculateproduct(int a, int b){

//        int product = a*b;
//         return product;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();

//         int product = calculateproduct(a, b);
//         System.out.println("product of two numbers is : "+product);

//     }
// }




// question 3 - find the factorial of any numebrs.


// public class Function{

//     public static void calcfactorial(int n){
//         if (n<0) {
//             System.out.println("invalid");
//             return;
//         }

//         int factorial = 1;

//         for (int i = n; i >= 1; i--) {
//             factorial = factorial*i;
            
//         }
//         System.out.println(factorial);
//         return;   //optional h kyuki hmne void use kiya 
//     }
    
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         calcfactorial(n);
//     }
// }


//  BONUS QUESTIONS:
// QUESTION   - Write a program to print fibonacci series of n terms where n is input by user: 
// 0 1 1 2 3 5 8 13 24.....
// in the fibonacci series, a number is the sum of the previous 2 numbers that cone before it.


public class fibonacciseries{
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int a = 0; int b = 1;

        // yha print krenge print fibonacci series 
        for (int i = 1; i <= n; i++) {
            System.out.println(a+ " ");
            int c = a+b;
            a=b;
            b=c;
            
        }


        
        

    }
}