//6. Write a Java program to remove the third element from an array list.
import java.util.ArrayList;
import java.util.Scanner;

public class question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(4654);
        list.add(376);
        list.add(7894);
        list.add(197);
        list.add(34);
        list.add(46);
        list.add(54);
        list.add(654);
        list.add(44);
        list.add(954);
        System.out.println("LIST "+list);
        System.out.println("THIRD ELEMENT REMOVED SUCCESSFULLY");
        list.remove(2);
        System.out.println("LIST "+list);
        
    }
}