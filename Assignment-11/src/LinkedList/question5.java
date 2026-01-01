//5. Write a Java program to insert the specified element at the specified position in the linked list
package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

 
public class question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Mango");
        list.add("Grapes");
        list.add("Watermelon");
        
        System.out.println("ORIGINAL LIST");
        System.out.println("LIST : "+list);
        
        System.out.println("Enter the Element : ");
        String element = sc.nextLine();
        System.out.println("Enter the Position : ");
        int position = sc.nextInt();
        
        list.set(position, element);
        
        System.out.println("MODIFIED LIST");
        System.out.println("LIST : "+list); 
    }
}
