//7. Write a Java program to insert the specified element at the front of a linked list.
package LinkedList;

import java.util.LinkedList;

 
public class question7 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        list.add("F");
        
        System.out.println("ORIGINAL LINKEDLIST : "+list);
        list.addFirst("A");
        System.out.println("LINKEDLIST AFTER INSERTING AT FIRST : "+list);
         
    }
   
}
