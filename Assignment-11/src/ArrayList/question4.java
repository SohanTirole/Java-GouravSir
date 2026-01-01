//4. Write a Java program to retrieve an element (at a specified index) from a given array list.
import java.util.ArrayList;
import java.util.Scanner;


public class question4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        
        list.add(450);
        list.add(485);
        list.add(452);
        list.add(4786);
        list.add(6714);
        list.add(56);
        list.add(45);
        list.add(896);
        
        System.out.println("LIST : "+list);
        
        System.out.println("Enter Index Postion  : ");
        int p;
        while(true){
            p = sc.nextInt();
            if(p>=0&&p<list.size())
                break;
            else
                System.out.println("Please enter valid index position");
        }
        System.out.println("Element at "+p+" index Postion : "+list.get(p));
        
        
        
        
        
    }
}
