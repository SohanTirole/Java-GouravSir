//13. Write a Java program to remove the first and last elements from a linked list.
package LinkedList;

import java.util.LinkedList;


public class question13 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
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
        
        list.removeFirst();
        list.removeLast();
        System.out.println("LINKEDLIST AFTER REMOVING FIRST AND LAST ELEMENT");
        System.out.println("LINKEDLIST : "+list);
    }
}
