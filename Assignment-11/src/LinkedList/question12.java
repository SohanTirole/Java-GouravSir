//12. Write a Java program to remove a specified element from a linked list. 
package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class question12 {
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
        
        System.out.println("LINKEDLIST : "+list);
        System.out.println("Enter the element which you want to remove");
        String element = sc.nextLine();
        
        int index = list.indexOf(element);
        
        list.remove(index);
        System.out.println("LIST AFTER REMOVING AN ELEMENT");
        System.out.println("LINKEDLIST : "+list);
    }
}