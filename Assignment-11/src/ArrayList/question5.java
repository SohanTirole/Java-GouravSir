//5. Write a Java program to update an array element by the given element.
import java.util.ArrayList;
import java.util.Scanner;


public class question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(16);
        list.add(43);
        list.add(19);
        list.add(76);
        list.add(347);
        list.add(3158);
        list.add(453);
        System.out.println("LIST : "+list);
        System.out.println("Array List length : "+list.size());
        System.out.println("Enter the Index postiont : ");
        int p;
        while(true){
            p = sc.nextInt();
            if(p>=0&&p<list.size())
                break;
            else
                System.out.println("Please enter the valid index postion");
        }
        System.out.println("Enter the element : ");
        int value = sc.nextInt();
        
        list.set(p,value);
        System.out.println("Element updated successfully : ");
        System.out.println("LIST : "+list);
    }
}