//19. Write a Java program for trimming the capacity of an array list.
package ArrayList;

import java.util.ArrayList;

 
public class question19 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(10);
        //System.out.println("Size : "+list.size());
        list.add(1465);
        list.add(146);
        list.add(17855);
        list.add(11235);
        list.add(1545);
        list.add(1355);
        list.add(15);
        //list.ensureCapacity(15); 
        System.out.println("Size : "+list.size()); 
        list.trimToSize();
        System.out.println(list); 
    }
}
