//5. Write a Java program to remove all elements from a priority queue.
package PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 *
 * @author patel
 */
public class question5 {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        Collections.addAll(queue,"Sohan","Shubham","Nirmal","Sourabh","Kartik");
        
        System.out.println("ORIGINAL QUEUE: "+queue);
        
        queue.clear();
        
        System.out.println("queue.clear() : "+queue);
        
    }

}
