//16. Write a Java program to shuffle elements in a linked list.
package LinkedList;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

public class question16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>();
        list.add("ram");
        list.add("shyam");
        list.add("rahul");
        list.add("riya");
        list.add("shubham");
        list.add("shree");
        list.add("priya");
        list.add("palak");
        list.add("atul");
        list.add("harshita");
        list.add("ronak");
        
        System.out.println("ORIGINAL LINKEDLIST : "+list);
        Collections.shuffle(list);
        System.out.println("SHUFFLE LINKEDLIST : "+list);
        
    }
}
