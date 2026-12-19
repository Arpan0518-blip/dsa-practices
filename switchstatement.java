
import java.util.Scanner;

public class switchstatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Press the required button below : ");
        int button = sc.nextInt();
         switch (button) {
             case 1 : System.out.println("namsete Arpan");
             break;
             case 2 : System.out.println("Hello Arpan");
             break;
             case 3: System.out.println("Ki hal chal Arpan");
             break;
             case 4 : System.out.println("Bonjour Arpan");
             break;
             
             default: System.out.println("invalid button");
                 
         }


    }
}
