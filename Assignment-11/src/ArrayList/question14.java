//14. Write a Java program that swaps two elements in an array list.
package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class question14 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("apple");
        list.add("banana");
        list.add("cherry");
        list.add("mango");
        list.add("pinepale");
        
        System.out.println("LIST BEFORE SWAP");
        System.out.println("List :"+list);
        Collections.swap(list, 2, 4);
        System.out.println("LIST AFTER SWAP");
        System.out.println("List :"+list);
        
    }
}
