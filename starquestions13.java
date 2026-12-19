
//     public static void main(String[] args) {
//         int n = 4;
//         int m = 5;

//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= m; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


// QUESTION NO - 2.

// public class starquestions2{
//     public static void main(String[] args) {
//         int n =  4;
//         int m = 5;
//         for(int i = 1; i<=n; i++){

//             for (int j = 1; j <=m; j++) {

//                 if (i ==1 || j==1|| i==n || j==m) {
//                     System.out.print("*");
                    
//                 }else{
//                     System.out.print(" ");
//                 }

                
                
//             }
//             System.out.println();
//         }
        
//     }


// }



// QUEATION NO - 3.

// public class starquestions3{

//     public static void main(String[] args) {
//         int n=4;
        
//         for (int i = 0; i <=n; i++) {
//             for (int j = 0; j <=i; j++) {
//                 System.out.print("*");

                
//             }
//             System.out.println();
//         }
//     }
// }


// question number -4.


// public class starquestions4{
//     public static void main(String[] args) {
//         int n=4;

//         for (int i=n; i>=1; i--) {
//             for (int j = 1; j <=i; j++) {
//                 System.out.print("*");
                
//             }
//             System.out.println();
            
//         }
//     }
// }


// QUESTION NUMBER -5.

// public class starquestions5{
//     public static void main(String[] args) {
//         int n=4;
         
//         for (int i= 1; i <=n; i++) {
        
//             for (int j = 1; j <= n-i; j++) {
//                 System.out.print(" ");
                
//             }
//             for (int j = 1; j <=i; j++) {
//                 System.out.print("*");
                
//             }
//             System.out.println();
            
//         }
//     }
// }


// QUESTION NO -6.
// public class starquestions6{
//     public static void main(String[] args) {
//         int n =5;
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <=i; j++) {
//                 System.out.print(j+ " ");
                
//             }
//             System.out.println();
            
//         }



//     }
// }


// question no -7.

// inverted half pyramid of numbers.


// public class starquestions7{
//     public static void main(String[] args) {
//         int n = 5;

//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= n-i+1; j++) {
//                 System.out.print(j);
                
//             }
//             System.out.println();
            
//         }
//     }
// }


// FLOYD'S TRAINGLE 
// QUESTION NO - 8


// public class starquestions8{
//     public static void main(String[] args) {
//         int n = 8;
//         int number = 1;

//         for (int i = 1; i <=n; i++) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print(number+ " ");
//                 // number = number+1 ||
//                  number++ ;
                
//             }
//             System.out.println();

            
//         }
//     }
// }



// 0-1 triangle 
// question number - 9.

// public class starquestions8{

//     public static void main(String[] args) {
        
//         int n = 5;
        
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <=i; j++) {

//                 int sum = i+j ;
//                 if (sum % 2 == 0 ) {
//                     System.out.print(1+ " ");
                    
//                 }else{
//                     System.out.print(0+ " ");
//                 }
               
                
                
//             }
//             System.out.println();
            
            
            
//         }

        
            
//         }
//     }





// ADVANCED STAR PATTER QUESTION.

// QUESTION NUMBER - 10.


// public class starquestions10{

//     public static void main(String[] args) {
//         int n = 4;
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");

                
//             }
//             int spaces = 2*(n-i);
//             for (int j = i; j <=spaces ; j++) {
//                 System.out.print( " ");
                
//             }
//             for (int j = 1; j <=i; j++) {
//                 System.out.print("*");
                
//             }
//             System.out.println();



            
//         }

//          for (int i = n; i >= 1; i--) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");

                
//             }
//             int spaces = 2*(n-i);
//             for (int j = i; j <=spaces ; j++) {
//                 System.out.print( " ");
                
//             }
//             for (int j = 1 ; j <=i; j++) {
//                 System.out.print("*");
                
//             }
//             System.out.println();



            
//         }
        
        

        
//     }
// }



// question number -11;

// solid rhombus 

// public class starquestions11{
//     public static void main(String[] args) {
        
//         int n = 5;


//         for (int i =1; i <= n; i++) {

//             // spaces dene ke liye
//             for (int j = 1; j <= n-i; j++) {
//                 System.out.print(" ");

               
                
//             }

//             for (int j = 1; j <=5; j++) {
//                 System.out.print("*");
                
//             }
//             System.out.println();


            
//         }
//     }
    
// }


// question number 12 .

// public class starquestions12{

//     public static void main(String[] args) {
        
//         int n = 5;

//         for (int  i = 1; i <= n;   i++) {
//             for (int j = 1; j <= n-i; j++){  // ye diya hmne space
//                 System.out.print(" ");
                
                
//             }
//             for (int j = 1; j <= i; j++){   // yha aapne numbers ko print krwayenge , print row number with row numbers of time , mtlb jitna row utna utne numbers 
//                 System.out.print(i+ " ");
                
//             }
//             System.out.println();

            
//         }
//     }
// }



// pallindrome question (most important).

// question number 13 -

public class starquestions13{
    public static void main(String[] args) {
        int n = 5;
        for (int i = 0; i <=n; i++) {
            for (int j = 1; j <=n-i; j++) {  // yha hm diye h space 
                System.out.print(" ");
                
            }
            // 1st half ko print
            for (int j = i; j >= 1; j--) {
                System.out.print(j);
                
            }
            // second half ko print
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
                
            }
            System.out.println();
        }
    }
    
} 