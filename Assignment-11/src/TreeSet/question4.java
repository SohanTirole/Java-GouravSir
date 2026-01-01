//4. Write a Java program to create a reverse order view of the elements contained in a given tree set.
package TreeSet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question4 {
     public static void main(String[] args) {
        Set<String> tree = new TreeSet<>();
        tree.add("Ramesh");
        tree.add("Suresh");
        tree.add("Rakesh");
        tree.add("Mohan");
        tree.add("Balram");
        tree.add("Chhagan");
        
        System.out.println("ORIGINAL TREESET : "+tree);
        
        ArrayList<String> list = new ArrayList<>(tree); 
        Collections.reverse(list);
        
         System.out.println("REVERSD TREESET : "+list);
    }
}
