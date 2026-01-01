//1. Write a Java program to create an array list, add some colors (strings) and print out the collection.

import java.util.ArrayList;

class Assignment11 {
    public static void main(String[] args) {
        ArrayList<String> color = new ArrayList<>();
        color.add("RED");
        color.add("GREEN");
        color.add("YELLOW");
        color.add("BLUE");
        color.add("BLACK");
        
        System.out.println("Colors : "+color);
    }
}
