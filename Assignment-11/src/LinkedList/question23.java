//23. Write a Java program to convert a linked list to an array list.
package LinkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class question23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>(); 
        list.add("priya");
        list.add("palak");
        list.add("atul");
        list.add("harshita");
        list.add("ronak");
        list.add("sohan");
        
        System.out.println("LINKEDLIST : "+list);
        ArrayList<String> arraylist = new ArrayList<>(list);
        System.out.println("ARRAYLIST : "+arraylist);
    }
}

