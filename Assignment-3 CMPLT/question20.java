/*
20) Program to get marks of 5 subjects from user and find out its grade using nested if else
Per>=75 && per<=100 Grade A
Per>=60 && per<75 Grade B
Per>=50 && per<60 Grade C
Per>=33 && per<50 Grade D
else Fail
*/
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter five subject Marks");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();

        int total = a+b+c+d+e;

        float per = (float)(total/500.0*100);
         

        if(per>=75 && per<=100)
            System.out.println("A grade");
        else if(per>=60 && per<75)
            System.out.println("B grade");
        else if(per>=50 && per<60)
            System.out.println("C grade");
        else if(per>=33 && per<50)
            System.out.println("D grade");
        else
            System.out.println("Fail");

    }
}