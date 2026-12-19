public class Main{


    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Arpan");

        for(int i = 0; i <sb.length()/2;i++){
            int front = i;
            int back = sb.length()-1-i;

            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);

            sb.setCharAt(front, backChar);
            sb.setCharAt(back, frontChar);


        }
        // sb.append("r");
        // sb.append("p");
        // sb.append("a");
        // sb.append("n");
         
        System.out.println(sb);



//         // characters at index 
//         System.out.println(sb.charAt(4));

//         // set charcter at index 
//         sb.setCharAt(0, 'd'); 
//         System.out.println(sb);

//         // when we have to insert the characters 

//         sb.insert(1,'a');
//         System.out.println(sb);

//         // delete the characters
//         sb.delete(0, 1);
//         System.out.println(sb);





        
        
    } 
}



// direct one line code for reversing, easy :


// public class Main {
//     public static void main(String[] args) {

//         String str = "Arpan";

//         // reverse kr rhe using StringBuilder
        //    yha string ko string builder me bdlenge , fir reverse krenge 
        // fir wapis string me change krenge kyuki hm string me hi value store krte h  
 
//         String reversed = new StringBuilder(str).reverse().toString();

//         System.out.println("Original: " + str);
//         System.out.println("Reversed: " + reversed);
//     }
// }