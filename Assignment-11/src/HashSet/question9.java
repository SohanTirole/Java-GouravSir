//9. Write a Java program to find numbers less than 7 in a tree set.
package HashSet;

import static java.lang.reflect.Array.set;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question9 {
    public static void main(String[] args) {
        TreeSet<Integer> tree = new TreeSet<>();
        Collections.addAll(tree,1,254,65,87,5,35,87,4,3,134,78,8,5,2,46,7,1);
        
        Iterator itr = tree.iterator();
        while(itr.hasNext()){
            int num = (int)itr.next();
            if(num<7)
                System.out.println(num);
        }
        
        
    }
}
