public class DoublyLinkedList {
    Node head, tail;

    class Node {
        int data;
        Node next, prev;

        Node(int data) {
            this.data = data;
        }
    }

    // Time Complexity: O(1)
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // Time Complexity: O(1)
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void printForward() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data +  " <--> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void printBackward() {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.data + " <--> ");
            temp = temp.prev;
        }
        System.out.println("null");
    }

    // Time Complexity: O(1)
    public void deleteFirst() {
        if (head == null) return;
        if (head == tail) {
            head = tail = null;
            return;
        }
        head = head.next;
        head.prev = null;
    }

    // Time Complexity: O(1)
    public void deleteLast() {
        if (head == null) return;
        if (head == tail) {
            head = tail = null;
            return;
        }
        tail = tail.prev;
        tail.next = null;
    }

    // Time Complexity: O(n)
    public void deleteByValue(int value) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;

        if (temp.data == value) {
            head = head.next;
            if (head != null) head.prev = null;
            System.out.println(value + " deleted.");
            return;
        }

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Value not found.");
            return;
        }
        
        if (temp.next == null) {
            tail = temp.prev;
        }

        if (temp.next != null) temp.next.prev = temp.prev;
        if (temp.prev != null) temp.prev.next = temp.next;

        System.out.println(value + " deleted.");
    }

    // Time Complexity: O(n)
    public void deleteBeforeValue(int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
    
        Node temp = head;
    
        while (temp != null && temp.data != value) {
            temp = temp.next;
        }
    
        if (temp == null) {
            System.out.println("Value not found");
            return;
        }
    
        if (temp.prev == null) {
            System.out.println("No previous node exists");
            return;
        }
    
        System.out.println(temp.prev.data + " deleted.");
    
        if (temp.prev.prev == null) {
            head = temp;
            temp.prev = null;
            return;
        }
    
        temp.prev = temp.prev.prev;
        temp.prev.next = temp;
    }

    // Time Complexity: O(n)
    public void deleteAfterValue(int value) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
    
        Node temp = head;
    
        while (temp != null && temp.data != value) {
            temp = temp.next;
        }
    
        if (temp == null) {
            System.out.println("Value not found");
            return;
        }
    
        if (temp.next == null) {
            System.out.println("No next node exists");
            return;
        }
    
        System.out.println(temp.next.data + " deleted.");
    
        if (temp.next.next == null) {
            temp.next = null;
            tail = temp;
            return;
        }
    
        temp.next = temp.next.next;
        temp.next.prev = temp;
    }

    // Time Complexity: O(n)
    public int findMin() {
        if (head == null) {
            System.out.println("List is empty");
            return -1;
        }
    
        int min = head.data;
        Node temp = head;
    
        while (temp != null) {
            if (temp.data < min) {
                min = temp.data;
            }
            temp = temp.next;
        }
    
        return min;
    }
    
    // Time Complexity: O(n)
    public int findMax() {
        if (head == null) {
            System.out.println("List is empty");
            return -1;
        }
    
        int max = head.data;
        Node temp = head;
    
        while (temp != null) {
            if (temp.data > max) {
                max = temp.data;
            }
            temp = temp.next;
        }
    
        return max;
    }
    

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.addFirst(20);
        dll.addFirst(10);

        dll.addLast(30);
        dll.addLast(40);
        dll.addLast(50);

        dll.printForward();
        dll.printBackward();

        // dll.deleteFirst();
        // dll.printForward();
        
        // dll.deleteLast();
        // dll.printForward();
        
        dll.deleteByValue(20);
        
        dll.deleteBeforeValue(30);
        // dll.deleteAfterValue(20);
        // dll.printForward();

        System.out.println("Minimum value = " + dll.findMin());
        System.out.println("Maximum value = " + dll.findMax());


    }
}
