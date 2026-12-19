public class towerofhanoi{
    public static void toh (int n, String source, String helper, String destination){

        if (n==1){
            System.out.println("transfer disk"+n + "from"+ source+ "to"+destination);
            return;

        }

        toh(n-1, source, destination, helper);
        System.out.println("transfer disk"+n + "from"+ source+ "to"+destination);

        toh(n-1, helper, source, destination);

    }

    public static void main(String[] args) {
        
        int n=5
        ;
        toh(n,"S", "h","d");
        
    }


}