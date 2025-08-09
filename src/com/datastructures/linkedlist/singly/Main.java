package com.datastructures.linkedlist.singly;
import java.util.Scanner;

public class Main<T> {
    public void main(String[] args) {

        SinglyLinkedList<Integer> list = new SinglyLinkedList<>();
        Scanner en = new Scanner(System.in);
        T data,index;
        int op,n;
        do {
            mostrarMenu();
            op = en.nextInt();
            switch (op) {
                case 1:
                    System.out.print("\n\t Intro data: ");
                    data = (T) en.next();

                    list.add((Integer) data);
                    break;
                    case 2:
                        list.toString();
                        break;
                        case 3:
                            System.out.print("\n\t Intro data: ");
                            data = (T) en.next();
                            list.addFirst((Integer) data);
                            break;
                        case 4:
                            System.out.print("\n\t Intro index: ");
                            data = (T) en.next();
                            System.out.print("\n\t Intro data: ");
                            index = (T) en.next();
                            list.set((Integer)index, (Integer) data);
                            break;
                        case 5:
                            System.out.print("\n\t Intro index: ");
                            n = en.nextInt();
                            list.get(n);
                            break;
                        case 6:
                            System.out.print("\n\t Intro data: ");
                            data = (T)en.next();
                            list.remove((Integer)data);
                            break;
                        case 7:
                            System.out.print("\n\t Intro data: ");
                            data = (T)en.next();
                            list.contains((Integer)data);
                            break;
                    }
                } while (op != 9);
            }

            static void mostrarMenu() {
                System.out.println("\t***MENU**");
                System.out.println("\t 1.  Insertar Dato");
                System.out.println("\t 2.  Listar Datos");
                System.out.println("\t 3.  insertar primero");
                System.out.println("\t 4.  Modificar datos");
                System.out.println("\t 5.  Mostrar un dato");
                System.out.println("\t 6.  Borrar dato");
                System.out.println("\t 7.  Buscar dato");
                System.out.println("\t 9.  Fin");
            }
}
