import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class CircularLinkedList {

    Node head = null;
    Node tail = null;

    // Insert at beginning
    void insertAtBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
    }

    // Insert at end
    void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            tail.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    // Delete a node
    void delete(int data) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        // Delete head
        if (head.data == data) {
            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
                tail.next = head;
            }
            System.out.println("Node deleted");
            return;
        }

        Node current = head;
        Node previous;

        do {
            previous = current;
            current = current.next;

            if (current.data == data) {
                previous.next = current.next;

                if (current == tail) {
                    tail = previous;
                }

                System.out.println("Node deleted");
                return;
            }
        } while (current != head);

        System.out.println("Element not found");
    }

    // Display list
    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("(back to head)");
    }

    public static void main(String[] args) {
        CircularLinkedList cll = new CircularLinkedList();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n---- Circular Linked List Menu ----");
            System.out.println("1. Insert at Beginning");
            System.out.println("2. Insert at End");
            System.out.println("3. Delete a Node");
            System.out.println("4. Display List");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter data: ");
                    cll.insertAtBeginning(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter data: ");
                    cll.insertAtEnd(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter data to delete: ");
                    cll.delete(sc.nextInt());
                    break;

                case 4:
                    cll.display();
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
