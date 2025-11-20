/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import View.Chat;

/**
 *
 * @author Sukhitha
 */
public class Link {
    private Node first;
    
    public int size(){
    int count = 0;
    Node temp = first;
    while (temp!=null){
            count++;
            temp = temp.next;
    }
    return count;
    }

    public void add (Chat chat){
    Node node = new Node (chat);
    if (first == null){
        first = node;
        return;
    }
    Node lastNode = first;

    while (lastNode.next!=null){
        lastNode = lastNode.next;
        
    }
    lastNode.next = node;
    }
    
    public void add (int index, Chat chat){
    if (index>=0&& index <=size()){
        Node node = new Node (chat);
        if (index == 0){
        node.next = first;
        first = node;
        return;
        }
        int count = 0;
        Node temp = first;
        while(count< index-1){
        count++;
        temp = temp.next;
        }
        node.next = temp.next;
        temp.next=node;
    }
    }
        public void addFirst(Chat chat) {
        add(0, chat);
    }

         public void addLast(Chat chat) {
        add(size(), chat);
    }
         public void remove (Chat chat){
         if (first==null){
         return;
         }  
         
        if (first.chat.equals(chat)){
            first = first.next;
            return;
        }
        
        Node prev = first;
        Node current = first.next;
        
        while (current!=null){
        if (current.chat.equals(chat)){
            prev.next = current.next;
            return;
        }
        prev = current;
        current = current.next;
        }
         }
         
        public Chat[] toArray() {
        Chat[] chat = new Chat[size()];
        Node temp = first;
        for (int i = 0; i < chat.length; i++) {
            chat[i] = temp.chat;
            temp = temp.next;
        }
        return chat;
    }

         
        class Node {

        Chat chat;
        Node next;

        public Node(Chat chat) {
            this.chat = chat;
        }
    }
         
    }
    

