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
public class question3 {
    public static void main(String args[]){
        HashSet<Integer> set=new HashSet<>();
        Collections.addAll(set,1,2,3,5,6,3,2,10);
        System.out.println("Number of items in hashset : "+set.size());
    }
}
