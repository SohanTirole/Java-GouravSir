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
public class question2 {
    public static void main(String[] args) {
        PriorityQueue<String> colors = new PriorityQueue<>();
        
        Collections.addAll(colors,"Red","Blue","White","Brown","Black","Syan");
        
        Iterator<String> itr = colors.iterator();
        while(itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}
