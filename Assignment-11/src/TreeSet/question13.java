//13. Write a Java program to get an element in a tree set that has a lower value than the given element.
package TreeSet;

import java.util.Collections;
import java.util.Scanner;
import java.util.TreeSet;


public class question13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> set = new TreeSet<>();
        Collections.addAll(set,45,1,87,2,47,15,34,38,75,19);
        
        System.out.println("Enter an element");
        int num = sc.nextInt();
        
        System.out.println(set.lower(num));
    }
    
}
