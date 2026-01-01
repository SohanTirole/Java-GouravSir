//20. Write a Java program to increase an array list size.
package ArrayList;

import java.util.ArrayList;

 
public class question20 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(5);
        System.out.println("Size : "+list.size());
        list.add(45);
        list.add(43);
        list.add(736);
        list.add(11);
        list.add(3136);
        list.add(79);
        list.add(135);
        
        System.out.println("LIST : "+list);
        list.ensureCapacity(10);
        System.out.println("Size : "+list.size());
    }
}
