
package com.mycompany.project;

public class CircularList {
    private Node current;
 public CircularList(){
     current=null;
 }  
public boolean isEmpty(){
    return current==null;
} 
 public void insert(Student value){
     Node newnode = new Node(value);
     if(isEmpty()){
         current=newnode;
         current.next=current;
     }
     else{
        newnode.next=current.next;
         current.next=newnode;
         current=newnode;
     }
 }
 public Student delete(){
     if(isEmpty())
         return null;
     Node temp;
     if(current.next==current){
        temp= current;
        current=null;
     }
     else{
         Node prev =current;
         while(prev.next!=current){
                prev=prev.next;
         }
     temp =current;
     prev.next=current.next;
     current=current.next;
             }
     return temp.data;
 }
             
 
}
