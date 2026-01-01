//11. Write a Java program to compare two sets and retain elements that are the same.
package HashSet;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author patel
 */
public class question11 {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        Collections.addAll(set,1,2,3,6,8,6,4,8,23,65,7534,23,68,9);
        
        Set<Integer> set1 = new HashSet<>();
        Collections.addAll(set1,1,2,3,6,8,6,4,8,23,65,7534,23,68,9);
        //Collections.addAll(set1,1,2,3,6,8,6,55,66,77,100,101,23,68,9);
        
        set.retainAll(set1);
        
        System.out.println("SET AFTER RETAIN ELEMENT THAT ARE SAME");
        System.out.println("SET : "+set1);
    }
}
