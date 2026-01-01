//22. Write a Java program to print all the elements of an ArrayList using the elements' position.
package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

 
public class question22 {
    public static void main(String[] args) { 
        ArrayList<String> list = new ArrayList<>();
        list.add("book");
        list.add("pen");
        list.add("chair");
        list.add("mango");
        list.add("table"); 
        list.add("keyboard"); 
        list.add("mouse"); 
        list.add("esticky note"); 
        
        for(int i=0 ; i<list.size() ; i++) {
            System.out.println(list.get(i));
        }
        
    }
}
