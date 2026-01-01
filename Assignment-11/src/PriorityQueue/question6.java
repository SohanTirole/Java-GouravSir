//6. Write a Java program to count the number of elements in a priority queue.
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PriorityQueue;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 *
 * @author patel
 */
public class question6 {
    public static void main(String[] args) {
        PriorityQueue<Integer> number = new PriorityQueue<>();
        Collections.addAll(number,45,485,1,485,156,478,23,4,2,49,67,984,32479,59); 
        System.out.println("ORIGINAL QUEUE : "+number);
        
        System.out.println("TOTAL ELEMENT : "+number.size());
        
    }
            
}
