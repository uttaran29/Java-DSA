import java.util.Scanner;

public class LL {

    private int size;

    Node head = null;

    LL() {
        this.size = 0;
    }

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
            size++;
        }
    }

    // ADDING NODE TO THE FIRST OF THE LIST

    public void addFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    // ADDING A NODE TO THE LAST OF THE LIST

    public void addLast(int data) {
        Node newNode = new Node(data);

        Node currNode = head;

        if (head == null) {
            head = newNode;
            return;
        } else {
            while (currNode.next != null) {
                currNode = currNode.next;
            }

            currNode.next = newNode;
        }
    }

    // PRINTING THE LIST

    public void printList() {
        Node currNode = head;

        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }

        while (currNode != null) {
            System.out.println(currNode.data);
            currNode = currNode.next;
        }
    }

    // DELETE AN ITEM FROM THE FIRST OF THE LIST

    public void deleteFirst() {
        if (head == null) {
            System.err.println("The list is empty");
            return;
        }

        size--;

        System.out.println("Deleted item --> " + head.data);

        head = head.next;
    }

    public void deleteLast() {
        Node tempNode1;
        Node tempNode2;

        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }

        size--;

        if (head.next == null) {
            System.err.println("Deleted item --> " + head.data);
            head = null;
            return;
        }
        tempNode1 = head;
        tempNode2 = head.next;

        while (tempNode2.next != null) {
            tempNode1 = tempNode1.next;
            tempNode2 = tempNode2.next;
        }

        System.out.println("Deleted item -->" + tempNode2.data);

        tempNode1.next = null;
    }

    // Getting the size of the linked list

    public void getSize() {
        System.out.println("Size of the linkedlist is --> " + size);
    }

    // Reversing the linked list in irrative way

    public void reverseIrr() {

        if (head == null || head.next == null) {
            return;
        }

        Node prevNode = head;
        Node currNode = head.next;

        while (currNode != null) {
            Node nextNode = currNode.next;
            currNode.next = prevNode;

            prevNode = currNode;
            currNode = nextNode;
        }

        head.next = null;
        head = prevNode;
    }

    // Reversing the linked list in Recursive way

    public Node reverseRecc(Node head){
        
        if(head == null || head.next == null){
            return head;
        }

        Node newNode = reverseRecc(head.next);
        head.next.next = head;
        head.next = null;
        
        return newNode;
    }

    public static void main(String args[]) {
        LL list = new LL();;
        Scanner sc = new Scanner(System.in);

        int ch = 0;
        int num = 0;

        do {
            System.out.println(
                    "\nEnter 1 : To add a number to the first of the linked list.\nEnter 2 : To add a number to the last of the list.\nEnter 3 : To print the list.\nEnter 4 : To delete an element from the first of the list.\nEnter 5 : To delete an element from the last of the list.\nEnter 6 : To get the size of the linkedlist.\nEnter 7 : To reverse the linked list in ittreative way.\nEnter 8 : To reverse the linked list in recurssive way.\nEnter 9 : To  exit.");
            System.out.println("Enter your choice -->");
            ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Enter the number to add first in the list -->");
                    num = sc.nextInt();

                    list.addFirst(num);
                    break;
                case 2:
                    System.out.println("Enter the number to add last in the list-->");
                    num = sc.nextInt();

                    list.addLast(num);
                    break;
                case 3:
                    list.printList();
                    break;
                case 4:
                    list.deleteFirst();
                    break;
                case 5:
                    list.deleteLast();
                    break;
                case 6:
                    list.getSize();
                    break;
                case 7:
                    list.reverseIrr();
                    System.out.println("After reversing the linked list -->");
                    list.printList();
                    break;
                case 8:
                    list.head = list.reverseRecc(list.head);
                    System.out.println("After reversing the linked list -->");
                    list.printList();
                    break;
                case 9:
                    return;
                default:
                    System.out.println("You have enter wrong choiche.\nPlease enter a valid choice.");
            }

        } while (ch != 9);

    }
}