//3. Write a Java program to add all the elements of a priority queue to another priority queue.
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PriorityQueue;

import java.util.Collections;
import java.util.Iterator;
import java.util.PriorityQueue;

/**
 *
 * @author patel
 */
public class question3 {
    public static void main(String[] args) {
        PriorityQueue<String> colors = new PriorityQueue<>();
        
        Collections.addAll(colors,"Red","Blue","White","Brown","Black","Syan");
        
        Iterator<String> itr = colors.iterator();
        System.out.println("Original Queue :");
        while(itr.hasNext()) {
            System.out.print(", "+itr.next());
        }
        
        PriorityQueue<String> another = new PriorityQueue<>(colors);
        Iterator<String> itr2 = another.iterator();
        System.out.println("\nCopied Queue :");
        while(itr2.hasNext()) {
            System.out.print(", "+itr2.next());
        }
    }
}
