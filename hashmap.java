// import java.util.*;

// public class hashmap {

//     public static void hashmap1(){

//         Map <String,Integer> mp = new HashMap<>();

//         // how to add the element
//         mp.put("Akash", 21);
//         mp.put("Arpan", 22);
//         mp.put("Arohi", 22);
//         mp.put("Ankit", 24);
//         mp.put("Aman", 25);

//         // getting the value of key from the hashmap
//         System.out.println(mp.get("Arpan"));

//         // changing or updating the value key in the hashmap
//         mp.put("Akash", 23);
//         mp.put("Arpan", 21);

//         // removing a pair from the hahmap
//         mp.remove("Akash");
//         System.out.println(mp);

//         // checking if the key is in the hashmap 
//         System.out.println(mp.containsKey("Arpan"));

//         // adding a new entry only if the new  key doesnt exist already 
//         mp.putIfAbsent("yashika", 30);  // will enter 
//         mp.putIfAbsent("Arpan", 21); // will not enter coz already exist
//         mp.putIfAbsent("Arohi", 22); // will not enter coz already exist


//         // get all the keys in the hashmap
//         System.out.println(mp.values());

//         // get all the enteries in the hashmap
//         System.out.println(mp.entrySet());
//         System.out.println();

//         // traversing all enterues 
//         for(String key : mp.keySet()){
//             System.out.printf("age of %s is %d\n", key, mp.get(key));

//         }
//         System.out.println();
//         for(var e : mp.entrySet()){
//             System.out.printf("age of %s is %d\n", e.getKey(), e.getValue());
//         }
        
        

//     }
//     public static void main(String[] args) {
//         hashmap1();

        
//     }
// }






//--------------------------------------------------------------------------------------------------------------------------


// question - find the most frequent element in the given array 

// import java.util.*;


// public class hashmap {
//     public static void main(String[] args) {
//         int arr [] = {1,3,3,3,3,2,2,2,2,1,4,1};
//         Map<Integer, Integer> freq = new HashMap<>();
//         for(int el : arr){
//             if (!freq.containsKey(el)) {
//                 freq.put(el, 1);     
//             }
//             else{
//                 freq.put(el, freq.get(el)+1);
//             }
//         }
//         System.out.println("the frequency Map is :"+freq.entrySet());
//         // System.out.println(freq.entrySet());
//         int mxfreq=0;
//         int ansKey = -1;
//         for(var e : freq.entrySet()){
//             if (e.getValue() >mxfreq) {
//                 mxfreq = e.getValue();
//                 ansKey =e.getKey();  
//             }
//         }
//         System.out.println("the maximum frequency of given arrray is: "+ansKey);
//     }
// }




// --------------------------------------------------------------------------------------------------------------------
// question - check weather the given string is anagram or not ?


// import java.util.HashMap;

// public class hashmap {

//     static HashMap<Character, Integer> makefreqMap(String str) {

//         HashMap<Character, Integer> mp = new HashMap<>();

//         for (int i = 0; i < str.length(); i++) {

//             Character ch = str.charAt(i);

//             if (!mp.containsKey(ch)) {
//                 mp.put(ch, 1);
//             } else {
//                 int currFreq = mp.get(ch);
//                 mp.put(ch, currFreq + 1);
//             }
//         }

//         return mp;
//     }

//     public boolean isAnagram(String s, String t) {

//         if (s.length() != t.length()) return false;

//         HashMap<Character, Integer> mp1 = makefreqMap(s);
//         HashMap<Character, Integer> mp2 = makefreqMap(t);

//         return mp1.equals(mp2);
//     }

//     public static void main(String[] args) {

//         hashmap obj = new hashmap();

//         String s = "list";
//         String t = "silent";

//         System.out.println(obj.isAnagram(s, t)); 
//     }
// }







// --------------------------------------------------------------------------------------------------------------------------

// ques - check weather the givern string is Isomorphic or not ?

// im



// -----------------------------------------------------------------------------
//  quest - two sum 


import java.util.HashSet;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> st = new HashSet<>();
        for (int num : nums) {
            st.add(num);
        }
        int maxStreak = 0;
        for (int num : st) {
            if (!st.contains(num - 1)) {
                int curr_num = num;
                int currStreak = 1;
                while (st.contains(curr_num + 1)) {
                    currStreak++;
                    curr_num++;
                }
                maxStreak = Math.max(maxStreak, currStreak);
            }
        }
        return maxStreak;
    }
}
