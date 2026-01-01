//11. Write a Java program to display elements and their positions in a linked list. 
package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class question11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");
        list.add("A");
        list.add("A");
        list.add("Y");
        list.add("G");
        list.add("D");
        list.add("F");
        list.add("N");
        list.add("D");
        list.add("M");
        list.add("B");
        list.add("C");
        list.add("L");
        list.add("D");
        list.add("M");
        list.add("L");
        list.add("E");
        list.add("Z");
        list.add("F");
        
        for(int i=0 ; i<list.size() ; i++)
        {
            System.out.println(i+" : "+list.get(i));
        }
    }
}
