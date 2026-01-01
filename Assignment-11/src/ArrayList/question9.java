//9. Write a Java program to copy one array list into another.
import java.util.ArrayList;

public class question9 {
    public static void main(String[] args) {
        ArrayList<String> list1 = new ArrayList<>();
        
        list1.add("apple");
        list1.add("banana");
        list1.add("mango");
        list1.add("cherry");
        
        System.out.println("LIST 1: "+list1);
        
        System.out.println("After Adding list1 and list2");
        ArrayList<String> list2 = new ArrayList<>(list1);
        System.out.println("LIST 2: "+list2);
        
    }
}