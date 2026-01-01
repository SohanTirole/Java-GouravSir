/*23) WAP showing the concept of Banking management system.Key Points to be included : 
a)	User needs to enter some basic details(like mail-Id, password, full name and age).*/
 
import java.io.Console;
import java.util.Scanner;
import java.util.Arrays;

// Base class for user details
class BasicDetail {
    Console console = System.console();
    protected static Scanner sc = new Scanner(System.in);

    public static final String MAROON_BG = "\u001B[48;5;124m"; 
    public static final String WHITE_TEXT = "\u001B[37m";    
    public static final String WHITE_BG = "\u001B[47m";      
    public static final String BLACK_TEXT = "\u001B[30m";    
    public static final String RESET = "\u001B[0m";    

    private String email;
    private char[] password;
    private String name;
    private int age;

    //FOR PERSONAL DETAIL
    void getBasicDetail() {
        
        System.out.println(MAROON_BG+WHITE_TEXT+"******************************\n Enter Your Personal Details  \n******************************"+RESET);
        //MAIL INPUT
        while (true) {
            System.out.print("Enter your email: ");
            email = sc.nextLine();
            if (email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                break;
            } else {
                System.out.println("Invalid email format. Please try again.");
            }
        }
        //PASSWORD IPNPUT
        password = console.readPassword("Enter your secret password: ");sc.nextLine();
        //NAME INPUT
        while (true) {
            System.out.print("Enter your name: ");
            name = sc.nextLine();
            if (name.matches("^[A-Za-z]+( [A-Za-z]+)*$"))
                break;
            else
                System.out.println("Invalid input. Name must contain only letters.\nPlease try again.");
        }
        //AGE
        while(true){
            System.out.print("Enter your Age: ");
            age = sc.nextInt();
            if(age<=109&&age>0)
                break;
            else
                System.out.println("Invalid input. Age must be positive and less then 110 year");
        }
        sc.nextLine();
    }
   
    //METHOD FOR PASSWORD MATCH IN MAIN
    char[] matchPassword() {
        return password;
    }

    //FOR GETTING AGE
    int getAge(){
        return age;
    }

    //BASIC DETAILS FOR PERSON
    void showBasicDetail() {
        // System.out.println("\n\n******************************");
        // System.out.println("    Central Bank of India");
        // System.out.println("******************************");
        System.out.println("Name     : " + name);
        System.out.println("Age      : " + age);
        System.out.println("Mail Id  : " + email);
        System.out.print("Password : ");
        for (char p : password) {
            System.out.print('*');//showing * as password
        }
        System.out.println();
    }
}

class JointAc extends BasicDetail {
    String spouseName;
    int spouseAge;
    int balance = 0;
    int dep,with,openingbal;

    void getJointAc() {
        System.out.println("\n");
        System.out.println(MAROON_BG+WHITE_TEXT+"***********************************"+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+" JOINT ACCOUNT CREATION DASHBOARD  "+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+"***********************************"+RESET);
        while (true) {
            System.out.print("Enter Spouse Name: ");
            spouseName = sc.nextLine();
            if (spouseName.matches("^[A-Za-z]+( [A-Za-z]+)*$"))
                break;
            else
                System.out.println("Invalid input. Name must contain only letters.\nPlease try again.");
        }
        while(true){
            System.out.print("Enter Spouse Age: ");
            spouseAge = sc.nextInt();
            if(spouseAge<=109&&spouseAge>0)
                break;
            else
                System.out.println("Invalid input. Age must be positive and less then 110 year");
        }
        do {
            System.out.print("Amount Deposit (min 5000): ");
            openingbal = dep = sc.nextInt();
        } while ( dep<5000);
        balance =  dep;
        System.out.println("Account Created. Current Balance: " + balance);
        sc.nextLine();
    }

    void display()
    {
        System.out.println();
        System.out.println();
        System.out.println(MAROON_BG+WHITE_TEXT+"**********************************"+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+"          JOINT ACCOUNT           "+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+"**********************************"+RESET);
        showBasicDetail();
        System.out.println("Spouse Name     : "+spouseName);
        System.out.println("Spouse Age      : "+spouseAge);
        System.out.println("Current Balance : "+balance);
    }

    void deposit() {
        dep = 0 ;
        while(true){
            System.out.print("\nEnter Amount: ");
            dep = sc.nextInt();
            if(dep>0)
                break;
            else
                System.out.println("Invalid Amount!\nPlease Enter Positive Amount");
        }
        sc.nextLine();
        balance += dep;
        System.out.println("Amount Deposited Successfully !!");
        System.out.println("Current Balance : " + balance);
    }

    void withdraw() {
        with = 0;
        while(true){
            System.out.print("\nEnter Withdraw Amount: ");
            with = sc.nextInt();
            if(with>0)
                break;
            else  
                System.out.println("Invalid Amount!\nPlease Enter Positive Amount");
        }
        if (balance >= with) {
            balance -= with;
            System.out.println("Amount Withdrawn Successfully !!");
        } else {
            System.out.println("Insufficient balance.");
        }
        System.out.println("Current Balance : " + balance);
    }

    void statement(){

    }
}

class SavingAc extends BasicDetail {
    String nomineeName;
    String nomineeAge;
    int balance = 0;
    int dep,with;

    void getSavingAc() {
        System.out.println();
        System.out.println();
        System.out.println(MAROON_BG+WHITE_TEXT+"***********************************"+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+" SAVING ACCOUNT CREATION DASHBOARD "+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+"***********************************"+RESET);
        System.out.print("Nominee Name : ");
        nomineeName = sc.nextLine();
        System.out.print("Nominee Age : ");
        nomineeAge = sc.nextLine();
        do {
            System.out.print("Amount Deposit (min 2000): ");
            dep = sc.nextInt();
            sc.nextLine();
        } while (dep<2000);
        balance = dep;
        System.out.println("Account Created. Current Balance: " + balance);
        sc.nextLine();
    }

     void display()
    {
        System.out.println();
        System.out.println();
        System.out.println(MAROON_BG+WHITE_TEXT+"**********************************"+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+"          SAVING ACCOUNT           "+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+"**********************************"+RESET);
        showBasicDetail();
        System.out.println("Nominee Name     : "+nomineeName);
        System.out.println("Nominee Age      : "+nomineeAge);
        System.out.println("Current Balance  : "+balance);
    }

   void deposit() {
        dep = 0;
        while(true){
            System.out.print("\nEnter Amount: ");
            dep = sc.nextInt();
            if(dep>0)
                break;
            else
                System.out.println("Invalid Amount!\nPlease Enter Positive Amount");
        }
        sc.nextLine();
        balance += dep;
        System.out.println("Amount Deposited Successfully !!");
        System.out.println("Current Balance : " + balance);
    }

    void withdraw() {
        with = 0;
        while(true){
            System.out.print("\nEnter Withdraw Amount: ");
            with = sc.nextInt();
            if(with>0)
                break;
            else  
                System.out.println("Invalid Amount!\nPlease Enter Positive Amount");
        }
        if (balance >= with) {
            balance -= with;
            System.out.println("Amount Withdrawn Successfully !!");
        } else {
            System.out.println("Insufficient balance.");
        }
        System.out.println("Current Balance : " + balance);
        sc.nextLine();
    }
}

class ChildAc extends BasicDetail {
    String guardianName;
    String guardianAge;
    int balance=0;
    int dep,with;

    void getChildAc() {
        System.out.println();
        System.out.println();
        System.out.println(MAROON_BG+WHITE_TEXT+"**********************************"+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+" CHILD ACCOUNT CREATION DASHBOARD "+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+"**********************************"+RESET);
        System.out.print("Guardian Name : ");
        guardianName = sc.nextLine();
        System.out.print("Guardian Age : ");
        guardianAge = sc.nextLine();
        do {
            System.out.print("Amount Deposit (min 1000): ");
            dep = sc.nextInt();
            sc.nextLine();
        } while (dep<1000);
        balance = dep;
        System.out.println("Account Created. Current Balance: " + balance);
        sc.nextLine();
    }
    void display()
    {
        System.out.println();
        System.out.println();
        System.out.println(MAROON_BG+WHITE_TEXT+"**********************************"+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+"          CHILD ACCOUNT           "+RESET);
        System.out.println(MAROON_BG+WHITE_TEXT+"**********************************"+RESET);
        showBasicDetail();
        System.out.println("Gardian Name    : "+guardianName);
        System.out.println("Gardian Age     : "+guardianAge);
        System.out.println("Current Balance : "+balance);
    }
    void deposit() {
        dep = 0;
        while(true){
            System.out.print("\nEnter Amount: ");
            dep = sc.nextInt();
            if(dep>0)
                break;
            else
                System.out.println("Invalid Amount!\nPlease Enter Positive Amount");
        }
        sc.nextLine();
        balance += dep;
        System.out.println("Amount Deposited Successfully !!");
        System.out.println("Current Balance : " + balance);
    }

    void withdraw() {
        with = 0;
        while(true){
            System.out.print("\nEnter Withdraw Amount: ");
            with = sc.nextInt();
            if(with>0)
                break;
            else  
                System.out.println("Invalid Amount!\nPlease Enter Positive Amount");
        }
        if (balance >= with) {
            balance -= with;
            System.out.println("Amount Withdrawn Successfully !!");
        } else {
            System.out.println("Insufficient balance.");
        }
        System.out.println("Current Balance : " + balance);
    }
}
class BankingManagement {
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    public static final String MAROON_BG = "\u001B[48;5;124m"; 
    public static final String WHITE_TEXT = "\u001B[37m";    
    public static final String WHITE_BG = "\u001B[47m";      
    public static final String BLACK_TEXT = "\u001B[30m";    
    public static final String RESET = "\u001B[0m";   

    public static void main(String[] args) {
        Console console = System.console();//FOR PASSWORD HIDE
        BasicDetail user = new BasicDetail();
        JointAc joint = new JointAc();
        SavingAc saving = new SavingAc();
        ChildAc child = new ChildAc();
        Scanner sc = BasicDetail.sc;

        //user.getBasicDetail();
         int j=0,s=0,c=0;
        boolean created = false;
        while (!created) {
            System.out.println();
            System.out.println();
            System.out.println(MAROON_BG+WHITE_TEXT+"******************************"+RESET);
            System.out.println(MAROON_BG+WHITE_TEXT+"       ACCOUNT TYPE MENU      "+RESET);
            System.out.println(MAROON_BG+WHITE_TEXT+"******************************"+RESET);
            System.out.println("Enter your Choice : ");
            System.out.println("JOINT AC : PRESS 'J' ");
            System.out.println("SAVING AC : PRESS 'S' ");
            System.out.println("CHILD AC : PRESS 'C' ");
            char choice = sc.next().toUpperCase().charAt(0);
            clearScreen();
            sc.nextLine();
           
            switch (choice) {
                case 'J':
                    joint.getBasicDetail();
                    joint.getJointAc();
                    created = true;
                    j++;
                    break;
                case 'S':
                    saving.getBasicDetail();
                    saving.getSavingAc();
                    created = true;
                    s++;
                    break;
                case 'C':if(user.getAge()<18){
                    child.getBasicDetail();
                    child.getChildAc();
                    created = true;
                    c++;
                }
                else{
                    System.out.println("You are not eligible for Child Account!");
                    sc.nextLine();
                }
                break;
                default:
                    System.out.println("Invalid Choice..! Please re-enter your choice.");
            }
        }
        System.out.println("\nPress Any key..!");
        sc.nextLine();
        clearScreen();
        boolean transact = true;
        while (transact) {
            boolean operation=true;
            int count=0;
            System.out.println();
            System.out.println();
            System.out.println(MAROON_BG+WHITE_TEXT+"******************************"+RESET);
            System.out.println(MAROON_BG+WHITE_TEXT+"       TRANSACTION MENU       "+RESET);
            System.out.println(MAROON_BG+WHITE_TEXT+"******************************"+RESET);
            System.out.println("Enter your Choice : ");
            System.out.println("DEPOSIT MONEY : PRESS 'D' ");
            System.out.println("WITHDRAW MONEY : PRESS 'W' ");
            System.out.println("EXIT : PRESS 'E' ");
            char choice = sc.next().toUpperCase().charAt(0);
            clearScreen();
            sc.nextLine();
            
            switch (choice) {
                case 'D':while(operation){ 
                            System.out.println();
                            System.out.println();
                            System.out.println(MAROON_BG+WHITE_TEXT+"******************************"+RESET);
                            System.out.println(MAROON_BG+WHITE_TEXT+"        DEPOSITE MENU         "+RESET);
                            System.out.println(MAROON_BG+WHITE_TEXT+"******************************"+RESET);
                            // char[] recheck = console.readPassword("Re-Enter your secret password: ");
                            // boolean passResult = Arrays.equals(user.matchPassword(), recheck);
                            // if (passResult) {
                                System.out.println("\nSelect Account: J (Joint), S (Saving), C (Child)");
                                char acct = sc.next().toUpperCase().charAt(0);
                                sc.nextLine();
                                if (acct == 'J'){
                                    if(j>0)
                                    {
                                        char[] recheck = console.readPassword("Re-Enter your secret password: ");
                                        boolean passResult = Arrays.equals(user.matchPassword(), recheck);
                                        if (passResult){
                                            joint.deposit();
                                            sc.nextLine();
                                        }
                                        else{
                                            System.out.println("Invalid Password..! Please try again..");
                                            count++;
                                            if(count>3)
                                                operation=false;
                                        }
                                    }
                                    else
                                    {
                                        System.out.println("Account not found");
                                        operation=true;
                                    }
                                }
                                else if (acct == 'S'){
                                    if(s>0)
                                    {
                                        char[] recheck = console.readPassword("Re-Enter your secret password: ");
                                        boolean passResult = Arrays.equals(user.matchPassword(), recheck);
                                        if (passResult){
                                            saving.deposit();
                                            sc.nextLine();
                                        }                       
                                        else{
                                            System.out.println("Invalid Password..! Please try again..");
                                            count++;
                                            if(count>3)
                                                operation=false;
                                        }
                                    }
                                    else
                                    {
                                        System.out.println("Account not found");
                                        operation=true;
                                        
                                    }
                                }
                                else if (acct == 'C'){
                                    if(c>0)
                                    {
                                        char[] recheck = console.readPassword("Re-Enter your secret password: ");
                                        boolean passResult = Arrays.equals(user.matchPassword(), recheck);
                                        if (passResult){
                                            child.deposit();
                                            sc.nextLine();
                                        }
                                        else{
                                            System.out.println("Invalid Password..! Please try again..");
                                            count++;
                                            if(count>3)
                                                operation=false;
                                        }
                                    }
                                    else
                                    {
                                        System.out.println("Account not found");
                                        operation=true;
                                        sc.nextLine();
                                    }
                                }
                                else{
                                    System.out.println("Invalid Account Choice.");
                                    clearScreen();
                                    operation=false;
                                    break;
                                }
                            System.out.println("\nPress any key..!");
                            sc.nextLine();
                            clearScreen();
                            operation=false;
                            //operation=true;
                }   
                break;
                case 'W':while(operation){
                        System.out.println();
                        System.out.println();
                        System.out.println(MAROON_BG+WHITE_TEXT+"******************************"+RESET);
                        System.out.println(MAROON_BG+WHITE_TEXT+"        WITHDRAW MENU         "+RESET);
                        System.out.println(MAROON_BG+WHITE_TEXT+"******************************"+RESET);
                        System.out.println("\nSelect Account: J (Joint), S (Saving), C (Child)");
                        char acct = sc.next().toUpperCase().charAt(0);
                        sc.nextLine();
                        if (acct == 'J'){
                            if(j>0)
                            {
                                char[] recheck = console.readPassword("Re-Enter your secret password: ");
                                boolean passResult = Arrays.equals(user.matchPassword(), recheck);
                                if (passResult){
                                    joint.withdraw();
                                    sc.nextLine();
                                }
                                else{
                                    System.out.println("Invalid Password..! Please try again..");
                                    count++;
                                    if(count>3)
                                        operation=false;
                                }
                            }
                            else
                            {
                                System.out.println("Account not found");
                                operation=true;
                                sc.nextLine();
                            }
                        }
                        else if (acct == 'S'){
                            if(s>0)
                            {
                                char[] recheck = console.readPassword("Re-Enter your secret password: ");
                                boolean passResult = Arrays.equals(user.matchPassword(), recheck);
                                if (passResult){
                                    saving.withdraw();
                                    sc.nextLine();
                                }                       
                                else{
                                    System.out.println("Invalid Password..! Please try again..");
                                    count++;
                                    if(count>3)
                                        operation=false;
                                }
                            }
                            else
                            {
                                System.out.println("Account not found");
                                operation=true;
                                sc.nextLine();
                            }
                        }
                        else if (acct == 'C'){
                            if(c>0)
                            {
                                char[] recheck = console.readPassword("Re-Enter your secret password: ");
                                boolean passResult = Arrays.equals(user.matchPassword(), recheck);
                                if (passResult){
                                    child.withdraw();
                                    sc.nextLine();
                                }
                                else{
                                    System.out.println("Invalid Password..! Please try again..");
                                    count++;
                                    if(count>3)
                                        operation=false;
                                }
                            }
                            else
                            {
                                System.out.println("Account not found");
                                operation=true;
                                sc.nextLine();
                            }
                        }
                        else{
                        System.out.println("Invalid Account Choice.");
                        clearScreen();
                        operation=false;
                        break;
                        } 
                    clearScreen();
                    operation=false;
                }
                case 'E':{
                    transact=false;
                    break;
                }
                default:
                    System.out.println("Invalid Choice..!! Please try again..");
                    break;
            }
        }
        System.out.println("Do you want to Display Account Holder Dtails!!\n Press : Yes or \nPress : N");
        char check = sc.next().toUpperCase().charAt(0);
        if(check == 'Y'){
            if(j>0)
                joint.display();
            else if(s>0)
                saving.display();
            else if(c>0)
                child.display();
            else
                System.out.println("Account not Found!!");
        }else if(check== 'N'){
            System.out.println("Thank you for using Central Bank!!");
        }else
            System.out.println("Invalid Choice!!");

        //TRANSACTION PERFORMED
        
    }
}

// char[] recheck = console.readPassword("Re-Enter your secret password: ");
//                         boolean passResult = Arrays.equals(user.matchPassword(), recheck);
//                         if (passResult) {
//                             System.out.println("\n\nSelect Account: J (Joint), S (Saving), C (Child)");
//                             char acctW = sc.next().toUpperCase().charAt(0);
//                             sc.nextLine();
//                             if (acctW == 'J') joint.withdraw();
//                             else if (acctW == 'S') saving.withdraw();
//                             else if (acctW == 'C') child.withdraw();
//                             else{
//                             System.out.println("Invalid Account Choice.");
//                             clearScreen();
//                             }
//                             operation=false;
//                             break;
//                         } else {
//                             System.out.println("Invalid Password..! Please try again..");
//                             count++;
//                             System.out.println("You have "+(3-count)+" attempst only..!");
//                             if(count>3)
//                                 operation=false;
//                         }
//                         clearScreen();
//                 }
//                 break;
//                 case 'E':
//                     transact = false;
//                     clearScreen();
//                     break;
//                 default:
//                     System.out.println("Invalid Choice..!! Please try again..");
//                     break;
//             }
//         }