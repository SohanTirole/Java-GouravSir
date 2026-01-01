//7. Write a Java program to search for an element in an array list
import java.util.ArrayList;
import java.util.Scanner;

public class question7 {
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
        System.out.println("LIST : "+list);
        System.out.println("Enter the elemnt which you want to search : \n");
        int element = sc.nextInt();
        int count=0;
        for(Integer emt : list){
            if(emt==element){
                System.out.println("Given element exists in ArrayList");
                count++;
                break;
            }
        }
        if(count==0)
            System.out.println("Given element not exists in ArrayList");
    }
}