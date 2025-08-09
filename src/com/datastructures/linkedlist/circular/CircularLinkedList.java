package com.datastructures.linkedlist.circular;


public class CircularLinkedList<T>{
    private Node<T> head;
    public static int size = 0;

    public CircularLinkedList(){
        this.head=null;
    }

    public void add(T data){
        Node<T> newNode = new Node<>(data);
        if(head==null){
            head=newNode;
            head.next = head;
        }else{
            Node<T> current = head;
            while(current.next != head){
                current = current.next;
            }
            current.next = newNode;
            current.next=head;
        }
        size++;
    }
    public void addFirst(T data){
        Node<T> newNode = new Node<>(data);
        if(head==null){
            head=newNode;
            head.next = head;
        }else{
            Node<T> current = head;
            while(current.next != head){
                current = current.next;
            }
            current.next = newNode;
            newNode.next=head;
            head=newNode;
        }
        size++;
    }
    @Override
    public String toString(){
        if(head == null){
            return "[]";
        }
        Node<T> current = head;
        StringBuilder sb = new StringBuilder("[");

        do{
            sb.append(current.data);
            if(current.next!=head){
                sb.append(",");
            }
            current = current.next;
        }while(current!=head);
        sb.append("]");
        return sb.toString();
    }
    public void get(int index){
        if(head ==null){
            System.out.println("Lista vacia");
            return;
        }
        if(index<0 || index < size){
            System.out.println("error,fuera de rango");
            return;
        }
        Node<T> current = head;
        for(int i=1;i<size;i++){
            current = current.next;
        }
        System.out.println(current.data);
    }
    public void set(T index,T data){
        if(head == null){
            System.out.println("Lista vacia");
            return;
        }
        Node<T> current = head;
        while(current.data!=index){
            current = current.next;
        }
        current.data = data;
        return;
    }
    public void remove(T data){
        if(head == null){
            System.out.println("Lista vacia");
            return;
        }
        if(head.data==data){
            head= head.next;
        }
       Node<T> current = head;
        do{
            if(current.data == data){
                current.next = current.next.next;
            }
            current = current.next;
        }while(current!=head);
    }
    public boolean contains(T data){
        if(head == null){
            System.out.println("Lista vacia");
            return false;
        }
        Node<T> current = head;
        do{
            if(current.data == data){
                return true;
            }
            current = current.next;
        }while(current!=head);
        return false;
    }
}
