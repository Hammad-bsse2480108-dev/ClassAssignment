public class QueueArray {
    
    private int[] arr;
    private int size;
    private int rear;
    private int front;

    public QueueArray(int capacity) {
        arr = new int[capacity];
        size = 0;
        front = 0;     
        rear = -1;     
    }

    public void enqueue(int value){
        if(size == arr.length){
            resize();
        }

        rear++;
        arr[rear] = value;
        size++;
        System.out.println(value + " Enqueued");

    }

    // resize
    private void resize() {
        int newSize = arr.length * 2;
        int[] newArr = new int[newSize];

        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }

        arr = newArr;
        System.out.println("Queue resized to " + newSize);
    }

    public int dequeue(){
        if(isEmpty()){
            System.out.println("Empty");
            return -1;
        }

        int removed = arr[front];
        for(int i = 0; i<rear; i++){
            arr[i] = arr[i+1];
        }

        rear--;
        size--;

        return removed;
    }
    
    public boolean isEmpty(){
        return size == 0;
    }

    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return arr[front];
    }

    public void printQueue(){
        System.out.print("Queue: ");
        for(int i = 0; i<=rear; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public int findMax() {
        int max = arr[0];
        for (int i = 0; i<=rear; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }
    public int findMin() {
        int min = arr[0];
        for (int i = 0; i<=rear; i++) {
            if (arr[i] < min) min = arr[i];
        }
        return min;
    }
   

    public static void main(String[] args) {
        QueueArray queue = new QueueArray(3);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        queue.printQueue();
        
        System.out.println("Dequeued Value = " + queue.dequeue());

        queue.printQueue();


        System.out.println("Maximum Element = " + queue.findMax());
        System.out.println("Minimum Element = " + queue.findMin());
    }
}
