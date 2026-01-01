/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package HashSet;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/**
 *
 * @author patel
 */
public class question2 {
    public static void main(String args[]){
        HashSet<Integer> set=new HashSet<>();
        Collections.addAll(set,1,2,3,5,6,3,2);
        Iterator itr=set.iterator();
        System.out.println("Elements in set");
        while(itr.hasNext()){
            System.out.println(itr.next());
        }
    }
}
