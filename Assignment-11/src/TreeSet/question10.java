//10. Write a Java program to get the element in a tree set which is greater than or equal to the given element.
package TreeSet;

import java.util.Collections;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Integer> tree = new TreeSet<>();
        Collections.addAll(tree,45,45,3,87,4,6,7,2,4,9,74); 
        System.out.println("ORIGINAL TREESET : "+tree);
        
        
        System.out.println("Enter any Number : ");
        int num = sc.nextInt();
        System.out.println("GREATER THEN OR EQUAL TO "+num);
        for(int element : tree){
           if(element>=num) 
                System.out.println(element);
        }   
    }
}
