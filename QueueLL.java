public class QueueLL {
    private Node front;
    private Node rear;

    public class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    // enqueue
    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println(value + " enqueued");
    }

    // dequeue
    public int dequeue() {
        if (front == null) {
            System.out.println("Queue Underflow");
            return -1;
        }

        int removed = front.data;
        front = front.next;

        if (front == null) rear = null;

        return removed;
    }

    // peek
    public int peek() {
        if (front == null) return -1;
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    // print queue
    public void printQueue() {
        System.out.print("Queue: ");
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public int findMax() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
    
        int max = front.data;
        Node temp = front;
    
        while (temp != null) {
            if (temp.data > max) {
                max = temp.data;
            }
            temp = temp.next;
        }
        return max;
    }
    
    public int findMin() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return -1;
        }
    
        int min = front.data;
        Node temp = front;
    
        while (temp != null) {
            if (temp.data < min) {
                min = temp.data;
            }
            temp = temp.next;
        }
    
        return min;
    }
    public static void main(String[] args) {
        QueueLL q = new QueueLL();
    
        q.enqueue(10);
        q.enqueue(30);
        q.enqueue(5);
        q.enqueue(20);
    
        q.printQueue();
    
        System.out.println("Maximum element: " + q.findMax());
        System.out.println("Minimum element: " + q.findMin());
    
    
        System.out.println("Dequeued: " + q.dequeue());
        System.out.println("Dequeued: " + q.dequeue());
    
        // Print after dequeue
        q.printQueue();
    
        
    }
        
    
}


// Array Queue has O(1) enqueue and dequeue operations but uses contiguous memory, which may 
// cause unused space or resizing overhead.

// Linked List Queue also has O(1) enqueue and dequeue but requires extra memory
//  for pointers in each node.

// Array Queue is more memory-efficient per element but less flexible in size.

// Linked List Queue is dynamic in size but consumes more memory due to pointer overhead.