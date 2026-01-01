//14. Write a Java program to retrieve and remove the first element of a tree set.
package TreeSet;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question14 {
    public static void main(String[] args) {
        TreeSet<Integer> set = new TreeSet<>();
        Collections.addAll(set,45,1,87,2,47,15,34,38,75,19);
        
        
        System.out.println("Original Tree Set : "+set);
        System.out.println(set.pollFirst());
        System.out.println("After Removing First Element in Tree Set");
        System.out.println("Tree Set : "+set);
    }
}
