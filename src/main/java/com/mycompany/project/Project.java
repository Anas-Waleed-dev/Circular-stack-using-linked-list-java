
package com.mycompany.project;

import java.util.Scanner;

public class Project {

    public static void main(String[] args) {
     Stack studentstack = new Stack();
     Scanner input = new Scanner(System.in);
     System.out.print("Enter the number of students you want to add: ");
     int numStudents = input.nextInt();
      input.nextLine();
     for (int i = 0; i < numStudents; i++) {
         System.out.println("\nEntering data for Student " + (i + 1) + ":");
            
            System.out.print("Enter Student Name: ");
            String name = input.nextLine();
           // input.nextLine();
            
            System.out.print("Enter Student ID: ");
            int id = input.nextInt();
            
            System.out.print("Enter Student Grade: ");
            double grade = input.nextDouble();
            input.nextLine();
           studentstack.push( new Student(name, id , grade));
     }
           System.out.println("---------------------------------------------------------");
              System.out.println("---------------------------------------------------------");
        while (!studentstack.isEmpty()) {
            Student s = studentstack.pop();
            if (s != null) {
                s.display();
            
            
        }
           
     }
         System.out.println("---------------------------------------------------------");
        System.out.println("Project successfully.");
    }
}
