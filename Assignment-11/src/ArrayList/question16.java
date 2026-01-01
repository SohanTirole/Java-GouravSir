//16. Write a Java program to clone an array list to another array list.
package ArrayList;

import java.util.ArrayList;

public class question16 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("book");
        list1.add("pen");
        list1.add("chair");
        list1.add("mango");
        list1.add("table");
        ArrayList<String> list2 = new ArrayList<>();
        list2 = (ArrayList<String>)list1.clone();
        System.out.println("CLONED LIST : "+list2); 
    }
}
