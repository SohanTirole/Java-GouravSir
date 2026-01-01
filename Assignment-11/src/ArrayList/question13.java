//13. Write a Java program to compare two array lists
package ArrayList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class question13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Apple");
        list1.add("Banana");
        list1.add("Graps");
        list1.add("Mango");
        list1.add("Potato");
        list1.add("Onion");
        list1.add("Watemelon");
        list1.add("litchi");
        
        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Apple");
        list2.add("Banana");
        list2.add("Graps");
        list2.add("Mango");
        list2.add("Potato");
        list2.add("Onion");
        list2.add("Watemelon");
        list2.add("litchi");
        
        ArrayList<String> list3 = new ArrayList<>();
        list3.add("Banana"); 
        list3.add("Mango");
        list3.add("Apple");
        list3.add("Potato");
        list3.add("Onion"); 
        list3.add("litchi");
        list3.add("Graps");
        list3.add("Watemelon");
        
        System.out.println("LIST 1 : "+list1);
        System.out.println("LIST 1 : "+list2);
        System.out.println("LIST 1 : "+list3);
        
        System.out.println("list1.equals(list2) : "+list1.equals(list2));
        System.out.println("list1.equals(list3) : "+list1.equals(list3));
        
    }
}