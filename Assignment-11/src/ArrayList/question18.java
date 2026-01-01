//18. Write a Java program to test whether an array list is empty or not.
package ArrayList;

import java.util.ArrayList;

public class question18 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("book");
        list1.add("pen");
        list1.add("chair");
        list1.add("mango");
        list1.add("table");
        
        System.out.println("LIST 1 : "+list1);
        
        System.out.println("list.isEmpty(): "+list1.isEmpty());
        list1.removeAll(list1);
        System.out.println("list1.removeAll(list1): "+list1);  
        System.out.println("list.isEmpty(): "+list1.isEmpty());
    }
}
