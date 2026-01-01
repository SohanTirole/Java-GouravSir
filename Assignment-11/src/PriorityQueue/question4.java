//4. Write a Java program to insert a given element into a priority queue.
package PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 *
 * @author patel
 */
public class question4 {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        Collections.addAll(queue,"Sohan","Shubham","Nirmal","Sourabh","Kartik");
        
        System.out.println("ORIGINAL QUEUE: "+queue);
        
        queue.add("Radheshyam");
        System.out.println("UPDATED QUEUE: "+queue);
        
        queue.add("Pyaremohan");
        System.out.println("UPDATED QUEUE: "+queue);
        
    }
}
