//15. Write a Java program that swaps two elements in a linked list.
package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class question15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>();
        list.add("ram");
        list.add("shyam");
        list.add("rahul");
        list.add("riya");
        list.add("shubham");
        list.add("shree");
        list.add("priya");
        list.add("palak");
        list.add("atul");
        list.add("harshita");
        list.add("ronak");
        
        System.out.println("ORIGINAL LIST : "+list);
        System.out.println("Enter the two position which you want to swap");
        int first,second;
        while(true) {
            first = sc.nextInt();
            second = sc.nextInt();
            if(first<list.size()&&second<list.size())
                break;
            else
                System.out.println("Please enter the valid index position");
        }
        String temp = list.get(first);
        list.set(first,(list.get(second)));
        list.set(second, temp);
        System.out.println("LINKED LIST AFTER SWAP");
        System.out.println("LIST : "+list);
         
    }
}
