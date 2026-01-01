//3. Write a Java program to iterate through all elements in a linked list starting at the specified position. 
package LinkedList;
 
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        list.add("sohan");
        list.add("mohan");
        list.add("siya");
        list.add("riya");
        list.add("rajesh");
        list.add("priya");
        list.add("ronak");
        list.add("rahul");
        
        Iterator<String> it = list.iterator();
        System.out.println("Enter the position where you want to iterate : ");
        int i = sc.nextInt(); 
//        while(it.hasNext()) {
//            System.out.println("\t"+it.next());
//        }
        for( ; i<list.size() ; i++ )
        {
            System.out.println(list.get(i));
        }
    }
}