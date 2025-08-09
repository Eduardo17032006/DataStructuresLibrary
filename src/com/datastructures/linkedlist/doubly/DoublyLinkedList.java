package com.datastructures.linkedlist.doubly;

public class DoublyLinkedList<T> {
    private Node<T> head;
    private Node<T> tail;
    public static int size = 0;

    public DoublyLinkedList(){
        this.head=null;
    }

    public void add(T data){
        Node<T> newNode = new Node<>(data);
        if(head==null){
            head=tail=newNode;
        }else{
            Node<T> current = head;
            while(current.next != null){
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
    public void addFirst(T data){
        Node<T> newNode = new Node<>(data);
        if(head==null){
            System.out.println("lista vacia");
            return;
        }
        newNode.next = head;
        head = newNode;
        size++;
    }
    @Override
    public String toString(){
        if(head == null){
            return "[]";
        }
        Node<T> current = head;
        StringBuilder sb = new StringBuilder("[");

        while (current != null){
            sb.append(current.data);
            if(current.next!=null){
                sb.append(",");
            }
            current = current.next;
        }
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
            head=head.next;
            head.prev=null;
            return;
        }
        Node<T> current = head;
        while(current!=null){
            if(current.data == data){
                current.next = current.next.next;
                current.prev = current.prev.prev;
                return;
            }
            current = current.next;
        }
    }
    public boolean contains(T data){
        if(head == null){
            System.out.println("Lista vacia");
            return false;
        }
        Node<T> current = head;
        while(current!=null){
            if(current.data == data){
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
