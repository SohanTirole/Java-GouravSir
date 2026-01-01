//11. Write a Java program to convert a Priority Queue element to string representations.
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PriorityQueue;

import java.util.PriorityQueue;

/**
 *
 * @author patel
 */
public class question11 {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        queue.add("Sohan");
        queue.add("Mohan");
        queue.add("Rohan");
        queue.add("Rakesh");
        
        System.out.println("ORIGINAL QUEUE :"+queue);
        
        String str = queue.toString();
        System.out.println("STRING RE-PRESENTATION "+str);
    }
}
