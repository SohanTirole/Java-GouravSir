//12. Write a Java program to change priorityQueue to maximum priority queue.
package PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 *
 * @author patel
 */
public class question12 {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>(Collections.reverseOrder());
        queue.add("Sohan");
        queue.add("Mohan");
        queue.add("Rohan");
        queue.add("Rakesh");
        
        System.out.println("ORIGINAL QUEUE :"+queue);
        
         
    }
}
