//17. Write a Java program to empty an array list.
package ArrayList;

import java.util.ArrayList;

 
public class question17 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("book");
        list1.add("pen");
        list1.add("chair");
        list1.add("mango");
        list1.add("table");
        
        System.out.println("LIST 1 : "+list1);
        list1.removeAll(list1);
        System.out.println("list1.removeAll(list1): "+list1); 
    }
}
