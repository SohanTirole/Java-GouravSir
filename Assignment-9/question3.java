/*
3. Employee Management System

Create a class Company that contains a non-static nested class Employee. Each Employee should have fields like name, id, and designation. 
The Company class should maintain a list of employees and provide methods to:

· Add a new employee

· Display all employees

· Search for an employee by ID

Add a static nested class CompanyPolicy that contains static methods to:

· Validate employee designation

· Enforce minimum working hours
*/
import java.util.Scanner;
class Company {
    int count = 0;                     
    Employee[] employees = new Employee[10]; 
    void addNewEmployee(String name, String id, String designation) {
       employees[count] = this.new Employee(name, id, designation);
        count++;
    }

    void displayEmployees() {
        for (int i = 0; i < count; i++) {
            System.out.println("Employee name : " + employees[i].name);
            System.out.println("Employee id : " + employees[i].id);
            System.out.println("Employee Designation : " + employees[i].designation);
            System.out.println();
        }
    }

    void searchId(String id) {
        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (id.equals(employees[i].id)) {
                System.out.println("Employee Name is : " + employees[i].name);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Employee Id not Found");
        }
    }

    class Employee {
        String name;
        String id;
        String designation;

        Employee(String name, String id, String designation) {
            this.name = name;
            this.id = id;
            this.designation = designation;
        }
    }

    static class CompanyPolicy {
        static void validateEmp() {
            System.out.println("Verified");
        }
        static void minWor() {
            System.out.println("Company Policy: 48 hours per week and 9 hours per day");
        }
    }
}

class TestMain {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Company c = new Company();

        c.addNewEmployee("Andrew Anderson","123","CEO");
        c.addNewEmployee("Peter Parker","124","ex CEO");
        c.addNewEmployee("Robin Sharma","125","manager");

        c.displayEmployees();
        System.out.println("Enter id : ");
        String id=sc.nextLine();
        c.searchId(id);

        Company.CompanyPolicy.minWor();
    }
}
