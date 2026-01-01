//9. Write a Java program to insert some elements at the specified position into a linked list.
package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class question9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>();
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        list.add("F");
        
        System.out.println("ORIGINAL LINKEDLIST : "+list);
        
        System.out.println("Enter the element: ");
        String element = sc.nextLine();
        System.out.println("Enter the position: ");
        int position;
        while(true) {
            position = sc.nextInt();
            if(position<list.size())
                break;
            else
                System.out.println("Please Enter Valid Position");
        }
        list.set(position, element);
        
        System.out.println("LINKEDLIST AFTER INSERTING ELEMENT: "+list);
    }
}
