//14. Write a Java program to remove all elements from a linked list.
package LinkedList;

import java.util.Collection;
import java.util.LinkedList;

public class question14 {
    public static void main(String[] args) { 
        Collection<String> list = new LinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        list.add("A");
        list.add("A");
        list.add("Y");
        list.add("G");
        list.add("D");
        list.add("F");
        list.add("N");
        list.add("D");
        list.add("M");
        list.add("B");
        list.add("C");
        list.add("L");
        list.add("D");
        list.add("M");
        list.add("L");
        list.add("E");
        list.add("Z");
        list.add("F");
        
        System.out.println("ORIGINAL LINKEDLIST : "+list);
        

        list.removeAll(list);
        System.out.println("LINKEDLIST AFTER REMOVING ALL ELEMENT");
        System.out.println("LINKEDLIST : "+list);
    }
}
