// import java.util.*;

// public class queue{
//     public static void main(String[] args) {
//        Queue<Integer> q = new LinkedList<>();
//        q.add(1);
//        q.add(2);
//        q.add(3);
//        q.add(4);
//        q.add(5);
//        System.out.println(q.size());
//        q.remove();
//        System.out.println(q);
//        q.poll();
//        System.out.println(q);
//        System.out.println(q.peek());
       

//     }
// }





// -------------------------------------------------------------------------------------------------------------------

// import java.util.*;

// public class queue{
//     public static void main(String[] args) {
//        Queue<Integer> q = new LinkedList<>();
//        q.add(1);
//        q.add(2);
//        q.add(3);
//        q.add(4);
//        q.add(5);
//        Queue <Integer> helper = new ArrayDeque<>();
//        while (q.size()>0) {
//         System.out.print(q.peek()+" ");
//         helper.add(q.poll()); 
        
//        }
//        while (helper.size()>0) {
//         q.add(helper.poll());
        
//        }
       

//     }
// }






// -----------------------------------------------------------------------------------------------------------------------


import java.util.*;

public class queue {

    public static class queueA {
        int f = -1;
        int r = -1;
        int size = 0;
        int arr[] = new int[5];
        public void add(int val) {
            if (r == arr.length - 1) {
                System.out.println("queue overflow!!");
                return;
            }
            if (f == -1) {
                f = r = 0;
                arr[0] = val;
            }
            else {
                arr[++r] = val;
            }
            size++;
        }
        public int remove() {
            if (size == 0) {
                System.out.println("queue is empty");
                return -1;
            }
            int x = arr[f];
            f++;
            size--;
            return x;
        }
        public void display() {
            if (size == 0) {
                System.out.println("queue is empty");
            }
            else {
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        queueA q = new queueA();
        q.display();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);

        q.display();
        System.out.println("Removed: " + q.remove());
        q.display();
    }
}
