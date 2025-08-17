class CircularQueueArray {
    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;
    
    public CircularQueueArray(int capacity) {
        this.capacity = capacity;
        this.queue = new int[capacity];
        this.front = -1;
        this.rear = -1;
        this.size = 0;
    }
    
    public boolean enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue penuh! Tidak bisa menambah " + data);
            return false;
        }
        
        if (isEmpty()) {
            front = 0;
            rear = 0;
        } else {
            rear = (rear + 1) % capacity;
        }
        
        queue[rear] = data;
        size++;
        return true;
    }
    
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return -1;
        }
        
        int data = queue[front];
        
        if (size == 1) {
            front = -1;
            rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
        
        size--;
        return data;
    }
    
    public boolean isEmpty() {
        return size == 0;
    }
    
    public boolean isFull() {
        return size == capacity;
    }
    
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return;
        }
        
        System.out.print("Queue Array: [");
        int current = front;
        for (int i = 0; i < size; i++) {
            System.out.print(queue[current]);
            if (i < size - 1) System.out.print(", ");
            current = (current + 1) % capacity;
        }
        System.out.println("]");
        System.out.println("Front: " + front + ", Rear: " + rear + ", Size: " + size);
    }
}

class QueueNode {
    int data;
    QueueNode next;
    
    public QueueNode(int data) {
        this.data = data;
        this.next = null;
    }
}

class CircularQueueLinkedList {
    private QueueNode rear;
    private int size;
    
    public CircularQueueLinkedList() {
        this.rear = null;
        this.size = 0;
    }
    
    public void enqueue(int data) {
        QueueNode newNode = new QueueNode(data);
        
        if (rear == null) {
            rear = newNode;
            rear.next = rear; // Circular menunjuk ke dirinya sendiri
        } else {
            newNode.next = rear.next; // Node baru menunjuk ke front
            rear.next = newNode;      // Rear menunjuk ke node baru
            rear = newNode;           // Update rear
        }
        size++;
    }
    
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return -1;
        }
        
        int data;
        
        if (size == 1) {
            data = rear.data;
            rear = null;
        } else {
            QueueNode front = rear.next;
            data = front.data;
            rear.next = front.next;
        }
        
        size--;
        return data;
    }
    
    public boolean isEmpty() {
        return rear == null;
    }
    
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue kosong!");
            return;
        }
        
        System.out.print("Queue Linked List: [");
        QueueNode current = rear.next; // Mulai dari front
        
        for (int i = 0; i < size; i++) {
            System.out.print(current.data);
            if (i < size - 1) System.out.print(", ");
            current = current.next;
        }
        System.out.println("]");
        System.out.println("Size: " + size);
    }
    
    public int getSize() {
        return size;
    }
}


public class CircularQueueData {
    public static void main(String[] args) {
        System.out.println("CIRCULAR QUEUE IMPLEMENTATION");
        System.out.println("=============================\n");
        
        // Data yang diberikan
        int[] data = {43, 5, 9, 42, 6, 11, 41, 7, 13, 100, 12, 70, 24, 40, 36, 16, 35, 14, 30, 25};
        
        System.out.print("Data yang akan diinput: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) System.out.print(", ");
        }
        System.out.println("\n");
        
        System.out.println("1. CIRCULAR QUEUE MENGGUNAKAN ARRAY");
        System.out.println("===================================");
        
        CircularQueueArray queueArray = new CircularQueueArray(25); // Kapasitas 25
        
        // Enqueue semua data
        System.out.println("Menambahkan semua data ke queue:");
        for (int value : data) {
            queueArray.enqueue(value);
        }
        queueArray.display();
        System.out.println();
        
        // Demonstrasi dequeue beberapa elemen
        System.out.println("Menghapus 3 elemen pertama:");
        for (int i = 0; i < 3; i++) {
            int removed = queueArray.dequeue();
            System.out.println("Dihapus: " + removed);
        }
        queueArray.display();
        System.out.println();
        
        // Demonstrasi enqueue lagi untuk menunjukkan sifat circular
        System.out.println("Menambah 3 elemen baru (99, 88, 77):");
        queueArray.enqueue(99);
        queueArray.enqueue(88);
        queueArray.enqueue(77);
        queueArray.display();
        System.out.println();
        

        System.out.println("2. CIRCULAR QUEUE MENGGUNAKAN LINKED LIST");
        System.out.println("========================================");
        
        CircularQueueLinkedList queueLinkedList = new CircularQueueLinkedList();
        
        // Enqueue semua data
        System.out.println("Menambahkan semua data ke queue:");
        for (int value : data) {
            queueLinkedList.enqueue(value);
        }
        queueLinkedList.display();
        System.out.println();
        
        // Demonstrasi dequeue beberapa elemen
        System.out.println("Menghapus 3 elemen pertama:");
        for (int i = 0; i < 3; i++) {
            int removed = queueLinkedList.dequeue();
            System.out.println("Dihapus: " + removed);
        }
        queueLinkedList.display();
        System.out.println();
    
    }
}