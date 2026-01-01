//7. Write a Java program to compare two priority queues.
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PriorityQueue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 *
 * @author patel
 */
public class question7 {
    public static void main(String[] args) {
        PriorityQueue<Integer> number = new PriorityQueue<>();
        Collections.addAll(number,45,485,1,485,156,478,23,4,2,49,67,984,32479,59); 
        PriorityQueue<String> string = new PriorityQueue<>();
        Collections.addAll(string,"Sohan","Shubham","Nirmal","Sourabh","Kartik");
        PriorityQueue<String> string1 = new PriorityQueue<>();
        Collections.addAll(string1,"Sohan","Shubham","Nirmal","Sourabh","Kartik");
        
        System.out.println("ORIGINAL QUEUE 1 : "+number); 
        System.out.println("ORIGINAL QUEUE 2 : "+string); 
        System.out.println("ORIGINAL QUEUE 3 : "+string1); 
        
        
        List<Integer> list1 = new ArrayList<>(number);
        List<String> list2 = new ArrayList<>(string);
        List<String> list3 = new ArrayList<>(string1);
        
        
        System.out.println("queue1 and queue2 : "+list1.equals(list2));
        System.out.println("queue2 and queue3 : "+list2.equals(list3));
    }
}
