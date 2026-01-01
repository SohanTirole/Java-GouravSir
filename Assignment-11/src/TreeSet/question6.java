//6. Write a Java program to clone a tree set list to another tree set.
package TreeSet;

import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question6 {
public static void main(String[] args) {
        TreeSet<String> tree = new TreeSet<>();
        tree.add("Ramesh");
        tree.add("Suresh");
        tree.add("Rakesh");
        tree.add("Mohan");
        tree.add("Balram");
        tree.add("Chhagan");
        
        TreeSet<String> tree1 = new TreeSet<>();
        tree1 =(TreeSet<String>) tree.clone();
        System.out.println("Cloned TreeSet: "+tree1);
        
    }    
}
