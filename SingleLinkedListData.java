// Node class untuk Single Linked List
class Node {
    int data;
    Node next;
    
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Single Linked List class
class SingleLinkedList {
    private Node head;
    
    public SingleLinkedList() {
        this.head = null;
    }
    
    // Method untuk insert di akhir list
    public void insert(int data) {
        Node newNode = new Node(data);
        
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }
    
    // Method untuk insert setelah nilai tertentu
    public void insertAfter(int afterValue, int newValue) {
        Node current = head;
        
        while (current != null && current.data != afterValue) {
            current = current.next;
        }
        
        if (current != null) {
            Node newNode = new Node(newValue);
            newNode.next = current.next;
            current.next = newNode;
            System.out.println("Berhasil insert " + newValue + " setelah " + afterValue);
        } else {
            System.out.println("Nilai " + afterValue + " tidak ditemukan!");
        }
    }
    
    // Method untuk delete nilai tertentu
    public void delete(int value) {
        if (head == null) {
            System.out.println("List kosong!");
            return;
        }
        
        // Jika yang dihapus adalah head
        if (head.data == value) {
            head = head.next;
            System.out.println("Berhasil delete " + value);
            return;
        }
        
        Node current = head;
        while (current.next != null && current.next.data != value) {
            current = current.next;
        }
        
        if (current.next != null) {
            current.next = current.next.next;
            System.out.println("Berhasil delete " + value);
        } else {
            System.out.println("Nilai " + value + " tidak ditemukan!");
        }
    }
    
    // Method untuk menampilkan semua data
    public void display() {
        if (head == null) {
            System.out.println("List kosong!");
            return;
        }
        
        Node current = head;
        System.out.print("Isi Linked List: ");
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
    
    // Method untuk menghitung jumlah node
    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
}

// Main class untuk testing
public class SingleLinkedListData {
    public static void main(String[] args) {
        System.out.println("SINGLE LINKED LIST IMPLEMENTATION");
        System.out.println("=================================\n");
        
        SingleLinkedList list = new SingleLinkedList();
        
        // Data yang diberikan
        int[] data = {43, 5, 9, 42, 6, 11, 41, 36, 16, 35, 14, 30, 25, 7, 13, 100, 12, 70, 24, 40};
        
        // Insert semua angka ke Single Linked List
        System.out.println("1. INSERT SEMUA ANGKA:");
        System.out.print("Data yang akan diinsert: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) System.out.print(", ");
        }
        System.out.println();
        
        for (int value : data) {
            list.insert(value);
        }
        
        list.display();
        System.out.println("Jumlah node: " + list.size());
        System.out.println();
        
        // Insert angka 15 setelah angka 12
        System.out.println("2. INSERT 15 SETELAH 12:");
        list.insertAfter(12, 15);
        list.display();
        System.out.println("Jumlah node: " + list.size());
        System.out.println();
        
        // Delete angka 24
        System.out.println("3. DELETE ANGKA 24:");
        list.delete(24);
        list.display();
        System.out.println("Jumlah node: " + list.size());
        System.out.println();

    }
}