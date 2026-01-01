//3. Write a Java program to add all the elements of a specified tree set to another tree set.
package TreeSet;

import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question3 {
    public static void main(String[] args) {
        Set<String> tree = new TreeSet<>();
        tree.add("Ramesh");
        tree.add("Suresh");
        tree.add("Rakesh");
        tree.add("Mohan");
        tree.add("Balram");
        tree.add("Chhagan");
        
        Set<String> tree1 = new TreeSet<>(tree);
        
        System.out.println("AFTER ADDING ELEMENT FROM THE tree TO tree1 ");
        System.out.println("tree1 : "+tree1);
        
        
        
        
    }
}
