//12. Write a Java program to remove all elements from a hash set.
package HashSet;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author patel
 */
public class question12 {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        Collections.addAll(set,"Apple","Bnana","Cherry","Mango","Litchi");
        System.out.println("ORIGINAL HASHSET : "+set);
        
        set.clear();
        System.out.println("SET AFTER clear() HASHSET : "+set);
    }
}
