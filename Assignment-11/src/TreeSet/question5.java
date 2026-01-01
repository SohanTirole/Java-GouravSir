//5. Write a Java program to get the first and last elements in a tree set.
package TreeSet;

import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question5 {
    public static void main(String[] args) {
        TreeSet<String> tree = new TreeSet<>();
        tree.add("Ramesh");
        tree.add("Suresh");
        tree.add("Rakesh");
        tree.add("Mohan");
        tree.add("Balram");
        tree.add("Chhagan");
        
        
        System.out.println("TreeSet : "+tree);
        
        System.out.println("First Element : "+tree.first());
        System.out.println("Last Element : "+tree.last());
    }
}
