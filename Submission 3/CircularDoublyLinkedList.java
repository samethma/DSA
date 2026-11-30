public class CircularDoublyLinkedList {

    class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
        }
    }

    Node head = null;

    // Insert at the end
    public void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            head.next = head;
            head.prev = head;
        } else {
            Node last = head.prev;

            last.next = newNode;
            newNode.prev = last;
            newNode.next = head;
            head.prev = newNode;
        }
    }

    // Display the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);

        System.out.println();
    }

    // Delete a node
    public void delete(int data) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {
            if (current.data == data) {

                if (current.next == current) {
                    head = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;

                    if (current == head) {
                        head = current.next;
                    }
                }

                System.out.println(data + " deleted");
                return;
            }

            current = current.next;

        } while (current != head);

        System.out.println(data + " not found");
    }

    public static void main(String[] args) {
        CircularDoublyLinkedList list =
                new CircularDoublyLinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);

        System.out.println("Circular Doubly Linked List:");
        list.display();

        list.delete(20);

        System.out.println("After deletion:");
        list.display();
    }
}
