//2. Write a Java program to iterate through all elements in a linked list.
package LinkedList;
 
import java.util.Iterator;
import java.util.LinkedList;

public class question2 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("sohan");
        list.add("mohan");
        list.add("siya");
        list.add("riya");
        list.add("rajesh");
        list.add("priya");
        list.add("ronak");
        list.add("rahul");
        
        Iterator<String> it = list.iterator();
        
        while(it.hasNext()) {
            System.out.println("\t"+it.next());
        }
    }
}
