//54) WAP to print all the odd numbers between two entered numbers
import java.util.Scanner;
class Test{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int a = sc.nextInt();
        System.out.print("Enter ending number: ");
        int b = sc.nextInt();

        System.out.println("Odd numbers between " + a + " and " + b + " are:");
        for (int i = a; i <= b; i++) {
            if (i % 2 != 0)
             {
                System.out.println(i);
            }
        }
    }
}
