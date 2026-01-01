/*
5. Online Course Platform

Create a class CoursePlatform with a nested class Course. Each course should have
a title, instructor, and list of enrolled students.

Implement methods to:

· Add a course
· Enroll a student
· Display course details

Add a static nested class PlatformStats to:

· Count total courses
· List all instructors
*/

import java.util.Scanner;

class CoursePlatform {
    Course[] courses = new Course[10]; 
    int courseCount = 0;

    void addCourse(String title, String instructor) {
        courses[courseCount] = new Course(title, instructor);
        courseCount++;
    }

    void enrollStudent(String ctitle, String sname) {
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].title.equals(ctitle)) {
                courses[i].addStudent(sname);
                break;
            }
        }
    }

    void displayCourseDetails() {
        for (int i = 0; i < courseCount; i++) {
            courses[i].displayInfo();
        }
    }

    // non static inner class
    class Course {
        String title;
        String instructor;
        String[] students = new String[10]; 
        int scount = 0;

        Course(String title, String instructor) {
            this.title = title;
            this.instructor = instructor;
        }

        void addStudent(String sname) {
            students[scount] = sname; 
            scount++;
        }

        void displayInfo() {
            System.out.println("Course : " + title);
            System.out.println("Instructor : " + instructor);
            System.out.print("Enrolled Students: ");
            for (int i = 0; i < scount; i++) {
                System.out.print(students[i]);
                if (i < scount - 1) {
                    System.out.print(", "); 
                }
            }
            System.out.println("\n");
        }
    }

    static class PlatformStats {
        static int countTotalCourses(Course[] courses, int courseCount) {
            return courseCount;
        }

        static void listAllInstructors(Course[] courses, int courseCount) {
            for (int i = 0; i < courseCount; i++) {
                System.out.println(courses[i].instructor);
            }
        }
    }
}

class TestMain {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        CoursePlatform platform = new CoursePlatform();
        platform.addCourse("Java Programming", "Alice");
        platform.addCourse("Web Development", "Bob");
        platform.addCourse("Data Science", "Carol");

        platform.enrollStudent("Java Programming", "Raj");
        platform.enrollStudent("Java Programming", "Kiran");
        platform.enrollStudent("Web Development", "Honey");
        platform.enrollStudent("Data Science", "Andrew");
        platform.enrollStudent("Data Science", "Peter");

        System.out.println("Course Details:");
        platform.displayCourseDetails();

        System.out.println("Total Courses: " +
                CoursePlatform.PlatformStats.countTotalCourses(platform.courses, platform.courseCount));
        System.out.println("Instructors:");
        CoursePlatform.PlatformStats.listAllInstructors(platform.courses, platform.courseCount);
    }
}
