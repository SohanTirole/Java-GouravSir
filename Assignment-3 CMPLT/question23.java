//23. A cashier has some amount of money(e.g. 4526).Write a program to calculate out how many currency of Rs.1000,Rs.500,Rs100, Rs50, Rs20, Rs10, Rs5, Rs2, Rs1 required.
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any amount");
        int amt = sc.nextInt();

        int r1000 = amt/1000;
        amt = amt%1000;
        int r500 = amt/500;
        amt = amt%500;
        int r100 = amt/100;
        amt = amt%100;
        int r50 = amt/50;
        amt = amt%50;
        int r20 = amt/20;
        amt = amt%20;
        int r10 = amt/10;
        amt = amt%10; 
        int r5 = amt/5;
        amt = amt%5;
        int r2 = amt/2;
        amt = amt%2;
        int r1 = amt/1;

        System.out.println("1000 : "+r1000+"\n500 : "+r500+"\n100 : "+r100+"\n50 : "+r50+"\n20 : "+r20+"\n10 : "+r10+"\n5 : "+r5+"\n2 : "+r2+"\n1 : "+r1);

    }
}