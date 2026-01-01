//10) check if both numbers are equals or not, if not then find out the greatest number
class Test
{
    public static void main(String args[])
    {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.println("Enter any two digit");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a==b)
            System.out.println("A and B Both are equal");
        else if(a>b)
            System.out.println("A is Greatest");
        else
            System.out.println("B is Greatest");
    }
}