
// import java.util.Scanner;

// public class condtionalstatement {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter you age: ");
//         int age = sc.nextInt();

//         if(age> 18){
//             System.out.println("Eligible to vote and Marry");

//         }
//         else{
//             System.out.println("Not Eligible to vote and Marry");
//         }

        
//         sc.close();


//     }
// }

import java.util.Scanner;

public class condtionalstatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the given number : ");
        int x = sc.nextInt();

        if (x%2==0) {
            System.out.println("The given number is even ");
            
        }

        else{
            System.out.println("The given number is odd ");
        }
    }
}

