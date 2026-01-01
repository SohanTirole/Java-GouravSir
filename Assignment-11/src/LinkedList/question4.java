//4. Write a Java program to iterate a linked list in reverse order.
package LinkedList;

import java.util.LinkedList;

public class question4 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("apple");
        list.add("banana");
        list.add("cherry");
        list.add("litchi");
        list.add("mango");
        
        for(int i = list.size()-1; i>=0 ; i--)
        {
            System.out.println(list.get(i));
        }
    } 
}
