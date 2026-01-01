//4) WAP to create a menu and perform all arithmetic operations with integer case and with special symbols
import java.util.Scanner;
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any two value..");
        int a = sc.nextInt();
        int b = sc.nextInt();

         System.out.println("Enter the case which you want to perform");
         System.out.println("Addition : + or 1");
         System.out.println("Subtraction : - or 2");
         System.out.println("Multiplication : * or 3");
         System.out.println("Division : / or 4");
         System.out.println("Modulus : % or 5 ");
         char ch = sc.next().charAt(0);
        System.out.println();
         if(ch=='1'||ch=='+')
            System.out.println("Addition  :  "+(a+b));
         else if(ch=='2'||ch=='-')
            System.out.println("Subtraction  :  "+(a-b));
         else if(ch=='3'||ch=='*')
            System.out.println("Multiplication  :  "+(a*b));
         else if(ch=='4'||ch=='/')
            System.out.println("Division  :  "+(a/b));
         else if(ch=='5'||ch=='%')
            System.out.println("Modular  :  "+(a%b));

         
         
    }
}