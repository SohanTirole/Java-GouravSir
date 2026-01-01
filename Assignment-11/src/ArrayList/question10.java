//10. Write a Java program to shuffle elements in an array list.
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class question10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Graps");
        list.add("Mango");
        System.out.println("LIST BEFORE SUFFELE");
        System.out.println("LIST : "+list);
        Collections.shuffle(list);
        System.out.println("LIST AFTER SUFFELE");
        System.out.println("LIST : "+list);
    }
}