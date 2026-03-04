public class LinkedList {
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node head;
    public LinkedList() {
        head = null;
    }
    public void append(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }
    public void prepend(int value) {
        Node newNode = new Node(value);
        newNode.next = head;
        head = newNode;
    }
    public boolean search(int key) {
        Node current = head;

        while (current != null) {
            if (current.data == key) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
    public void display() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }
    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        list.append(10);
        list.append(20);
        list.append(30);

        System.out.println("Initial List:");
        list.display();

        System.out.println("Search 20: " + list.search(20));

        list.prepend(5);
        System.out.println("After prepend 5:");
        list.display();
    }
}