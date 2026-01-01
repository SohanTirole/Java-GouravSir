//8. Write a Java program to compare two tree sets.
package TreeSet;

import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question8 {
    public static void main(String[] args) {
        TreeSet<String> tree = new TreeSet<>();
        tree.add("Ramesh");
        tree.add("Suresh");
        tree.add("Rakesh");
        tree.add("Mohan");
        tree.add("Balram");
        tree.add("Chhagan");
         
        
        TreeSet<String> tree1 = new TreeSet<>();
        tree1.add("Ramesh");
        tree1.add("Suresh");
        tree1.add("Rakesh");
        tree1.add("Mohan");
        tree1.add("Andrew");
        tree1.add("Balram");
        tree1.add("Chhagan");
        
        System.out.println("First Tree : "+tree);
        System.out.println("First Tree1 : "+tree1);
        
        if(tree.equals(tree1))
            System.out.println("Both Tree Set Are Equal");
        else
            System.out.println("Both Tree Set Aren't Equal");
        
    }
}
