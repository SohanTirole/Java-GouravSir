//6) WAP to create a menu of 5 items regarding spare parts of a vehicle and take individually the units and price of each part and then find out the total cost. 
import java.util.Scanner;
class Parts
{
    Scanner sc = new Scanner(System.in);
    String name;
    int unit;
    float price;
    void getdata()
    {
        System.out.println();
        System.out.print("Enter Name of Parts : ");
        name = sc.nextLine();
        System.out.print("Enter Unit  : ");
        unit = sc.nextInt();
        System.out.print("Enter Price : ");
        price = sc.nextFloat();
    }   
}
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Parts part[] = new Parts[5];

        for(int i=0 ; i<5 ; i++)
        {
            part[i] = new Parts();
            part[i].getdata();
        }
        System.out.println();
        int total = 0;
        System.out.println("##List of Parts##");
        for(int i=0 ; i<5 ; i++)
        {
            System.out.println(part[i].name);
            total += part[i].unit*part[i].price;
        }
        System.out.println("\nTotal : "+total);

    }
}