package org.example;

public class Node{
    String key;
    String value;
    Node next;
    Node prev;
    Node(String key, String value){
        this.key=key;
        this.value=value;
        this.next=null;
        this.prev=null;
    }
    Node(){
        this.key="";
        this.value="";
        this.next=null;
        this.prev=null;
    }
}
