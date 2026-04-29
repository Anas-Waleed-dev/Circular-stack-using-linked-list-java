
package com.mycompany.project;
public class Stack {
   private CircularList list; 
   public Stack(){
       list =new CircularList();
   }
   public void push(Student s){
       list.insert(s);
       
   }
   public Student pop(){
    return list.delete();
   }
   public boolean isEmpty(){
       return list.isEmpty();
   }
}
