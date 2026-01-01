//2. Write a Java program to iterate through all elements in a tree set.
package TreeSet;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author patel
 */
public class question2 {
   public static void main(String[] args) {
        Set<String> color = new TreeSet<>();
        Collections.addAll(color,"Red","Blue","Black","Orange","Pink");
        
        Iterator<String> itr = color.iterator();
        
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
        
    } 
}
