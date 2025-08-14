
package algo_pro;

class WeightedNode {
    Object data;
    int weight;
    WeightedNode next;

    public WeightedNode(Object data, int weight) {
        this.data = data;
        this.weight = weight;
        this.next = null;
    }
}

class WeightedLinkedList {
    WeightedNode head;

    public WeightedLinkedList() {
        this.head = null;
    }

    public void add(Object data, int weight) {
        WeightedNode newNode = new WeightedNode(data, weight);
        if (head == null) {
            head = newNode;
            return;
        }
        WeightedNode current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void display() {
        WeightedNode current = head;
        while (current != null) {
            System.out.print("(" + current.data + ", " + current.weight + ") -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

public class adjLunDDW {
    public static void main(String[] args) {
        WeightedLinkedList L1 = new WeightedLinkedList();
        WeightedLinkedList L2 = new WeightedLinkedList();
        WeightedLinkedList L3 = new WeightedLinkedList();

        System.out.println("Adjacency undirected weighted linked list:");
        L1.add("a", 2);
        L1.add("b", 1);
        L1.add("a", 5);
        L1.add("e", 3);
        L1.add("d", 4);
        L1.add("c", 2);
        L1.display();

        L2.add("b", 3);
        L2.add("a", 2);
        L2.add("e", 1);
        L2.add("c", 4);
        L2.add("f", 2);
        L2.display();

        L3.add("d", 1);
        L3.add("c", 3);
        L3.add("a", 2);
        L3.display();
    }
}

