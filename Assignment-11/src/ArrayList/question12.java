//12. Write a Java program to extract a portion of an array list
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class question12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Graps");
        list.add("Mango");
        list.add("Potato");
        list.add("Onion");
        list.add("Watemelon");
        list.add("litchi");
        
        System.out.println("LIST BEFORE EXTRACT");
        System.out.println("LIST : "+list);
        List<String> sublist = list.subList(2,6);
        System.out.println("Extracted Portion from list :");
        System.out.println("LIST : "+sublist);
    }
}