//16. Write a Java program to remove a given element from a tree set.
package TreeSet;
 
import java.util.Collections;
import java.util.Scanner;
import java.util.TreeSet;

public class question16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> set = new TreeSet<>();
        Collections.addAll(set,45,1,87,2,47,15,34,38,75,19);
       
        System.out.println("Enter any element : ");
        int num = sc.nextInt();
        
        System.out.println("ORIGINAL TREESET : "+set);
        int original = set.size();
        System.out.println(original);
        set.remove((Integer)num);
        int aremove = set.size();
        System.out.println(aremove);
        if(aremove<original)
            System.out.println("AFTER REMOVING AND ELEMENT \nTREESET : "+set);
        else
            System.out.println("GIVEN ELEMENT NOT EXIST IN TREESET");
                
        
    }
}
