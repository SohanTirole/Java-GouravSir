//16) Check if both numbers are equals or not, if not then find out the greatest number
import java.util.Scanner;
class Test
{
    void greatest()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a==b)
            System.out.println("Both are equal");
        else if(a>b)
            System.out.println("A is Greatest");
        else 
            System.out.println("B is Greatest");
    }
    public static void main(String args[])
    {
        Test obj = new Test();

        obj.greatest();
    }
}