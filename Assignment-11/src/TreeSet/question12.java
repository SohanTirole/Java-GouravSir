//12. Write a Java program to get the element in a tree set strictly greater than or equal to the given element.
package TreeSet;

import java.util.Collections;
import java.util.Scanner;
import java.util.TreeSet;

public class question12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> set = new TreeSet<>();
        Collections.addAll(set,45,1,87,2,47,15,34,38,75,19);
        
        System.out.println("Enter any Number : ");
        int num = sc.nextInt();
        System.out.println("HIGHER THEN "+num+" : "+set.higher(num));
        System.out.println("EQUAL TO    "+num+" : "+set.contains(num));
    }
}