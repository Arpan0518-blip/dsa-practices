// public class strings {
//     public static void main(String[] args) {

//         String fristname = " Arpan";
//         String lastname = " Upadhyay";
//         String fullname = fristname+lastname;
//         System.out.println(fullname);

//         System.out.println(fullname.length());

//         // charAt- name ko ek ek krke print krega ek line ek word 
//         for (int i = 0; i < fullname.length(); i++) {
//             System.out.println(fullname.charAt(i));
            
//         }


        


//     }
// }
 

// do strings ko compare krna 

public class strings {
    public static void main(String[] args) {
        String name1 = "arpan";
        String name2 = "daarpan";

        if (name1.compareTo(name2) == 0) {
            System.out.println("String are equal");


            
        }else{
            System.out.println("strings are not equal");
        }

    }

}