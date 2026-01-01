//2. Write a Java program to iterate through all elements in an array list.
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        
        System.out.println("Enter List Value!");
        for(int i=0 ; i<10 ; i++){
            list.add(sc.nextInt());
        }
        
        Iterator itr = list.iterator();
        while(itr.hasNext()){
            System.out.print(itr.next()+"\t");
        }
    }
}
