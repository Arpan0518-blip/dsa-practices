
//         if (n==0){
//             return ;
//         }

//         System.out.println(n);
//         printnumb (n-1);
//     }

//     public static void main(String[] args) {
        
//         int n= 5;
//         printnumb(n);

//     }



// }


// public class recursion {

//     public static void printnumb (int n ){

    
//         if(n==6){
//             return;

//         }

//         System.out.println(n);
//         printnumb(n+1);
//     }

//     public static void main(String[] args) {
//         int n =1;
//         printnumb(n);
//     }
// }



// public class recursion {
//     public static void main(String[] args) {
//         int n = 5;
//         int sum = 0;

//         for (int i = 0; i <=n; i++) {
//             sum += i;

            
//         }
//         System.out.println(sum);

//     }



    

        
//     }



// public class recursion {

//     public static void main(String[] args) {
//         int n =5;
//         int fact = 1;

//         for (int i = 1; i <=n; i++) {
//             fact = fact * i;

            
//         }

//         System.out.println(fact);
//     }
// }



// public class recursion {

//     public static void main(String[] args) {
//         int n = 10;
//         int a= 0, b = 1;
//         for (int i = 1; i <= n; i++) {
//             System.out.println(a +" ");
             

//             int c = a+b;
//             a=b;
//             b=c;


            
//         }
//     }
// }


public class recursion {

    public static int power(int x, int n ){

        if(n==0){
            return 1;
        }else {
            return x * power(x,n-1);


        }
        
    }
    public static void main(String[] args) {
        int x =2;
        int n =5;

        System.out.println(power(x, n));
    }
    
}