//21. Write a Java program to replace the second element of an ArrayList with the specified element.
package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

 
public class question21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        list.add("book");
        list.add("pen");
        list.add("chair");
        list.add("mango");
        list.add("table");
        System.out.println("LIST BEFORE REPLACE: ");
        System.out.println(list);
        System.out.println("Enter any String : ");
        String elmt = sc.nextLine();
        list.set(1,elmt);
        System.out.println("LIST AFTER REPLACE: ");
        System.out.println(list);
    }
}
