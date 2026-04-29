
package com.mycompany.project;

public class Student {
    String name;
    int id;
    double numericgrade;
    public Student(String name,int id,double grade ){
        this.id =id;
        this.name=name;
        numericgrade=grade;
    }    
    public void display(){
        System.out.println("Name: "+name+"\nID: "+id+"\nGrade:"+numericgrade);
    }    
}

