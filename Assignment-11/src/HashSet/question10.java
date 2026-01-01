//10. Write a Java program to compare two hash set.
package HashSet;

import java.util.Collections;
import java.util.HashSet;

/**
 *
 * @author patel
 */
public class question10 {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        Collections.addAll(set,1,2,3,6,8,6,4,8,23,65,7534,23,68,9);
        
        HashSet<Integer> set1 = new HashSet<>();
        Collections.addAll(set,1,2,3,6,8,6,4,8,23,65,7534,23,68,9);
        
        if(set.equals(set1))
            System.out.println("Both are equal");
        else
            System.out.println("Both are different");
                    
      
    }
}
