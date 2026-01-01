 //11. Write a Java program to reverse elements in an array list.
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class question11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        
        list.add(450);
        list.add(485);
        list.add(452);
        list.add(4786);
        list.add(6714);
        list.add(56);
        list.add(45);
        list.add(896);
        
        System.out.println("ORIGINAL LIST");
        System.out.println("LIST : "+list);
        System.out.println("LIST AFTER REVERS");
        Collections.reverse(list);
        System.out.println(list);
    }
}
