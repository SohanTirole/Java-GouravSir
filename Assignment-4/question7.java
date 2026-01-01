/*7) WAP to enter source, destination,date, day and time and creates a menu for reservation where user needs to select vehicle type then selects no. Of seats for males, females and children and also calculate the fare according to senior citizen criteria. Note : No bookings will be considered for Saturday and Sunday */
import java.util.Scanner;
class Travel
{
    Scanner sc = new Scanner(System.in);
    String source,destination,date,day,time,vehicle;
    char gender;
    int age;
    float seat;
    void getdata()
    {
        System.out.println("\n=====Welcome Tirole Bus Service=====");
        System.out.print("\nSource : ");
        source = sc.nextLine().toUpperCase();
        System.out.print("Destinatio : ");
        destination = sc.nextLine().toUpperCase();
        System.out.print("Date : ");
        date = sc.nextLine().toUpperCase();
        System.out.print("Enter Day Number : ");
        int num = sc.nextInt();
        switch(num)
        {
            case 1 : day = "SUNDAY";
                    num = 0;
                    break;
            case 2 : day = "MONDAY";
                    num = 1;
                    break;
            case 3 : day = "TUESDAY";
                    num = 1;
                    break;
            case 4 : day = "WEDNESDAY";
                    num = 1;
                    break;
            case 5 : day = "THURSDAY";
                    num = 1;
                    break;
            case 6 : day = "FRIDAY";
                    num = 1;
                    break;
            case 7 : day = "SATURDAY";
                    num = 0;
                    break;
            default : System.out.println("Invalid Inpurt");
        }
        if(num==0)
            System.out.print("Sorry, our services are not available on "+day);
        else
        {
            System.out.println("Time : ");
            time = sc.nextLine();
            menu();
            
            int tem=0;
            do{
                System.out.println("Please let us know Type of Bus :\nAc Bus : 1\nNon Ac Bus : 2");
                tem = sc.nextInt();
            }while(tem<1&&tem>2);
            if(tem==1)
                vehicle = "Ac Bus";
            else if(tem==2)
                vehicle = "Non Ac Bus";

            seats();
            sc.nextLine();
            System.out.print("\nEnter your Gender(M/F) : ");
            gender = sc.next().toUpperCase().charAt(0);
            System.out.print("Enter you Age : ");
            age = sc.nextInt();
            System.out.print("Enter you seat no. : ");
            int reenter=1;
            do{
                if(reenter==0)
                    System.out.println("\nPlease Enter Valid Seat No.");
                seat = sc.nextFloat(); 
                if(age<60)
                {
                    if(age<=12)
                    {
                        if(seat>=4&&seat<=5.4)
                        {
                            System.out.println("Allocate : "+seat);
                            reenter=1;
                        }
                        else
                        {
                            System.out.println("Invalid Seat");
                            reenter=0;
                        }
                    }
                    else if(gender=='M'&&age>12)
                    {
                        if(seat>=6&&seat<=8.4)
                        {
                            System.out.println("Allocate : "+seat);
                            reenter=1;
                        }
                        else
                        {
                            System.out.println("Invalid Seat");
                            reenter=0;
                        }
                    }
                    else if(gender=='F'&&age>12)
                    {
                        if(seat>=1&&seat<=3.4)
                        {
                            System.out.println("Allocate : "+seat);
                            reenter=1;
                        }
                        else
                        {
                            System.out.println("Invalid Seat");
                            reenter=0;
                        }
                    }
                }
                else if(age>=60)
                {
                    if(gender=='M'||gender=='F')
                    {
                        if(seat>=9&&seat<=10.4)
                        {
                            System.out.println("Allocate : "+seat);
                            reenter=1;
                        }
                        else
                        {
                            System.out.println("Invalid Seat");
                            reenter=0;
                        }
                    }   
                }
            }while(reenter==0);
        }    
    }
    void menu()
    {
        
        System.out.println("\n\n=============Reservation=============");
        System.out.println("Source : "+source+",\tDestination : "+destination);
        System.out.println("Date : "+date+", Day :"+day+",Time : "+time+"\n");

    }
    void seats()
    {
        System.out.println("\n=====Available Seates====");
        System.out.println("\nRow 1 :  1.1, 1.2     1.3, 1.4  : Female");
        System.out.println("\nRow 2 :  2.1, 2.2     2.3, 2.4  : Female");
        System.out.println("\nRow 3 :  3.1, 3.2     3.3, 3.4  : Female");
        System.out.println("\nRow 4 :  4.1, 4.2     4.3, 4.4  : Children");
        System.out.println("\nRow 5 :  5.1, 5.2     5.3, 5.4  : children");
        System.out.println("\nRow 6 :  6.1, 6.26    6.3, 6.4  : Male");
        System.out.println("\nRow 7 :  7.1, 7.2     7.3, 7.4  : Male");
        System.out.println("\nRow 8 :  8.1, 8.2     8.3, 8.4  : Male");
        System.out.println("\nRow 9 :  9.1, 9.2     9.3, 9.4  : Seniors");
        System.out.println("\nRow 10 :  10.1, 10.2     10.3, 10.4  : Seniors");
    }
}
class Test
{
    public static void main(String args[])
    {
        Travel travel[] = new Travel[1];
        for(int i=0 ; i<travel.length ; i++)
        {
            travel[i] = new Travel();
            travel[i].getdata();
        }

    }
}