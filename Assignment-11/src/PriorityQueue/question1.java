//1. Write a Java program to create a priority queue, add some colors (strings) and print out the elements of the priority queue.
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
public class question1 {
    public static void main(String[] args) {
        PriorityQueue<String> colors = new PriorityQueue<>();
        
        Collections.addAll(colors,"Red","Blue","White","Brown","Black","Syan");
        System.out.println("QUEUE : "+colors);
        
    }
            
}
