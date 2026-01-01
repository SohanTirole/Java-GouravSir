//8. Write a Java program to retrieve the first element of the priority queue.
package PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 *
 * @author patel
 */
public class question8 {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        Collections.addAll(queue,"Sohan","Shubham","Nirmal","Sourabh","Kartik");
        
        System.out.println("ORIGINAL QUEUE: "+queue);
        
        System.out.println("First Element :"+queue.peek());
    }
}

