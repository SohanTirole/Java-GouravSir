/*8) WAP to create a medical equipment menu for retailer and whole seller where retailers sees only 5 medicines and purchase of medicine units is not more than 5 whereas wholesaler sees list of 10 medicines and purchase of units is not more than 100 , prices of medicine would be in double.*/
import java.util.Scanner;
class Medicine
{
    Scanner sc = new Scanner(System.in);
    String name;
    int unit,uunit;
    double price;
    void getdata()
    {
        System.out.print("Enter Medicine Name  : ");
        name = sc.nextLine();
        System.out.print("Enter Medicine Unit   : ");
        unit = sc.nextInt();
        System.out.print("nEnter Medicine Price : ");
        price = sc.nextFloat();
        System.out.println();
    }
   void purchase(int i)
    {
        System.out.println(i+" . "+name);
        do{
            if(uunit>unit)
                System.out.println("Available Unit : "+unit+"\n Please enter unit in between");
            System.out.print("Enter Unit : ");
            uunit = sc.nextInt();    
        }while(uunit>unit);
    }
    
}
class Test
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Medicine medicine[] = new Medicine[10];
        Test obj = new Test();


        System.out.println("-------Enter 10 Medicine-------");
        for(int i=0 ; i<10 ; i++)
        {
            medicine[i] = new Medicine();
            System.out.println("Enter "+(i+1)+" Medicine..");
            medicine[i].getdata();
        }
        System.out.println("Do you want to Purchase Medicine(Y/N)..");
        char ch = sc.next().toUpperCase().charAt(0);
        if(ch=='Y')
        {
            System.out.println("Please let us know are you Whole-Seller(W) or Retailer(R)");
            char tem =  sc.next().toUpperCase().charAt(0);
            if(tem=='W')
            {
                System.out.println("===>Medicine List<===");
                for(int i=0 ; i<10 ; i++)
                {
                    //  medicine[i].purchase(i);
                    do{
                        medicine[i].purchase(i);
                    }while(medicine[i].unit>10);
                }
                System.out.println();
            }
            else  if(tem=='R')
            {
                System.out.println("===>Medicine List<===");
                for(int i=0 ; i<5 ; i++)
                {
                    //medicine[i].purchase(i);
                    do{
                        medicine[i].purchase(i);
                    }while(medicine[i].uunit>5);
                }
            }
        }
    }
}