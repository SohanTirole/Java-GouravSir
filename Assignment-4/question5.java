//5) WAP to create a menu and find out area of circle, square, rectangle and trapezium 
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
         System.out.println("Area of Circle : 1");
         System.out.println("Area of Square : 2");
         System.out.println("Area of Rectangle : * or 3");
         System.out.println("Area of Trapexium : 4");
         int ch = sc.nextInt();
        System.out.println();
        switch(ch)
        {
            case 1 :{
                System.out.println("Area of Circle : "+(a*b/2));
            }
            case 2 :{
                System.out.println("Area of Square : "+(a*b));
            }
            case 3 :{
                System.out.println("Area of Rectangle : "+(a*b));
            }
            case 4 :{
                
            }
            default : System.out.println("Invalid Input..");
        }
         
    }
}