//1. Write a Java program to create a tree set, add some colors (strings) and print out the tree set.
package TreeSet;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question1 {
    public static void main(String[] args) {
        Set<String> color = new TreeSet<>();
        Collections.addAll(color,"Red","Blue","Black","Orange","Pink");
        
        System.out.println("TREE SET :"+color);
    }
  
}
