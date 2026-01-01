//10. Write a Java program to get the first and last occurrence of the specified elements in a linked list.
package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class question10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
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
        
        System.out.println("ORIGINAL LIST : "+list);
         
        System.out.println("Enter the Element : "); 
        String element = sc.nextLine();
        int first = list.indexOf(element);
        int last = list.lastIndexOf(element);
        
        if(first != -1)
        {
            System.out.println("First occurrence of "+element+" : "+first);
            System.out.println("Last occurrence of "+element+" : "+last);
        } else {
            System.out.println(element+" not found in LinkedList");
        }
        
    }
}
