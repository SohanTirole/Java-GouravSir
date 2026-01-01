//15. Write a Java program to join two array lists.
package ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class question15 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("apple");
        list.add("banana");
        list.add("cherry");
        list.add("mango");
        list.add("pinepale");
        
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("book");
        list1.add("pen");
        list1.add("chair");
        list1.add("mango");
        list1.add("table");
        
        System.out.println("AFTER JOINING LIST1 TO LIST");
        list.addAll(list1);
        System.out.println("List "+list);
        
        
    }
}
