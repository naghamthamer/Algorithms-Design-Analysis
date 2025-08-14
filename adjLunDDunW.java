
package algo_pro;

 class node {
    Object data;
    node next;

    public node(Object data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    node head;

    public LinkedList() {
        this.head = null;
    }

    public void add(Object data) {
        node newNode = new node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void display() {
        node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

public class adjLunDDunW {
    public static void main(String[] args) {
        LinkedList L1 = new LinkedList();
        LinkedList L2 = new LinkedList();
        LinkedList L3 = new LinkedList();

        System.out.println("Adjacency directed unweighted linked list:");
        L1.add("a");
        L1.add("b");
        L1.add("e");
        L1.add("d");
        L1.display();

        L2.add("e");
        L2.add("c");
        L2.add("f");
        L2.display();
    }
}


