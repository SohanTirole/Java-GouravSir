//3. Write a Java program to insert an element into the array list at the first position.
import java.util.ArrayList;
import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList();
        
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);

        System.out.println("LIST : "+list);
        
        System.out.println("Enter an element : ");
        int item = sc.nextInt();
        list.set(0, item);
        System.out.println("\nList after adding the Element");
        System.out.println("LIST : "+list);
        
        
        
        
    }
}