//22. Write a Java program to check if a particular element exists in a linked list.
package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class question22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>(); 
        list.add("priya");
        list.add("palak");
        list.add("atul");
        list.add("harshita");
        list.add("ronak");
        list.add("sohan");
        
        System.out.println("Enter any String: ");
        String element = sc.nextLine();
        int count=0;
        for(int i=0 ; i<list.size() ; i++)
        {
            if(element.equals(list.get(i)))
            {
                count++;
                break;
            }
        }
        
        if(count>0)
            System.out.println(element+" Exists");
        else
            System.out.println(element+" not Exists");
    }
}

