//8. Write a Java program to sort a given array list.
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

 public class question8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(454);
        list.add(768);
        list.add(7345);
        list.add(164);
        list.add(1894);
        list.add(7768);
        list.add(7345);
        list.add(1364);
        list.add(1998);
        System.out.println("Array List Befor Sorting..");
        System.out.println("LIST : "+list);
        Collections.sort(list);
        System.out.println("Array List After Sorting..");
        System.out.println("Ascending Order");
        System.out.println("LIST : "+list);
        Collections.sort(list,Collections.reverseOrder());
        System.out.println("\nDcending Order");
        System.out.println("LIST : "+list);
        
    }
}