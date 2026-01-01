/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package HashSet;

import java.util.Collections;
import java.util.HashSet;

/**
 *
 * @author patel
 */
public class question6 {
    public static void main(String args[]){
        HashSet<Integer> set=new HashSet<>();
        Collections.addAll(set,1,2,3,5,6,3,2,10);
        HashSet <Integer> set1=(HashSet<Integer>) set.clone();
        System.out.println("Set Elements");
        System.out.println(set);
        System.out.println("Set1 Elements");
        System.out.println(set1);
        
    }
}
