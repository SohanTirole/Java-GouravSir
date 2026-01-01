//9. Write a Java program to find numbers less than 7 in a tree set.
package TreeSet;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
 
public class question9 {
    public static void main(String[] args) {
        Set<Integer> tree = new TreeSet<>();
        Collections.addAll(tree,45,45,3,87,4,6,7,2,4,9,74); 
        System.out.println("ORIGINAL TREESET : "+tree);
        
        System.out.println("LESS THEN 7 NUMBER IN TREE SET");
        for(int num : tree){
           if(num<7) 
                System.out.println(num);
        }   
    }
}
