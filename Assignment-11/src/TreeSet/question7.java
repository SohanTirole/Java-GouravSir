//7. Write a Java program to get the number of elements in a tree set.
package TreeSet;

import static java.lang.reflect.Array.set;
import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question7 {
    public static void main(String[] args) {
        TreeSet<String> tree = new TreeSet<>();
        tree.add("Ramesh");
        tree.add("Suresh");
        tree.add("Rakesh");
        tree.add("Mohan");
        tree.add("Balram");
        tree.add("Chhagan");
        
        System.out.println("ORIGINAL TREESET : "+tree);
        System.out.println("NUMBER OF ELEMNT IN TREESET : "+tree.size());
        
    }    
}
