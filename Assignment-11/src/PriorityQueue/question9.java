//9. Write a Java program to retrieve and remove the first element.
package PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 *
 * @author patel
 */
public class question9 {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        Collections.addAll(queue,"Sohan","Shubham","Nirmal","Sourabh","Kartik");
        
        System.out.println("ORIGINAL QUEUE: "+queue); 
        
        System.out.println("FIRST ELEMENT: "+queue.poll());
        System.out.println("QUEUE: "+queue); 
    }
}
