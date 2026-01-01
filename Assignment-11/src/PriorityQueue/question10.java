//10. Write a Java program to convert a priority queue to an array containing all its elements.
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
public class question10 {
    public static void main(String[] args) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        Collections.addAll(queue,"Sohan","Shubham","Nirmal","Sourabh","Kartik");
        
        System.out.println("ORIGINAL QUEUE: "+queue); 
        
        String[] arr = queue.toArray(new String[0]);//convert into array
        for(String str : arr) {
            System.out.println(str);
        } 
    }
}
