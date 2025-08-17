public class HashTableLinearProbing {
    private String[] table;
    private boolean[] isOccupied;
    private int size;
    private int capacity;
    
    public HashTableLinearProbing(int capacity) {
        this.capacity = capacity;
        this.table = new String[capacity];
        this.isOccupied = new boolean[capacity];
        this.size = 0;
    }
    
    // Hash function: sum of ASCII values % capacity
    private int hashFunction(String key) {
        int sum = 0;
        for (char c : key.toCharArray()) {
            sum += (int) c;
        }
        return sum % capacity;
    }
    
    // Insert with Linear Probing
    public void insert(String key) {
        if (size >= capacity) {
            System.out.println("Hash table penuh!");
            return;
        }
        
        int hashValue = hashFunction(key);
        int originalHash = hashValue;
        
        System.out.print("Insert '" + key + "' -> hash(" + hashValue + ")");
        
        // Linear probing jika collision
        while (isOccupied[hashValue]) {
            System.out.print(" -> collision! coba index " + (hashValue + 1) % capacity);
            hashValue = (hashValue + 1) % capacity;
            
            // Cegah infinite loop
            if (hashValue == originalHash) {
                System.out.println(" -> Hash table penuh!");
                return;
            }
        }
        
        table[hashValue] = key;
        isOccupied[hashValue] = true;
        size++;
        System.out.println(" -> disimpan di index " + hashValue);
    }
    
    // Search method
    public int search(String key) {
        int hashValue = hashFunction(key);
        int originalHash = hashValue;
        
        while (isOccupied[hashValue]) {
            if (table[hashValue].equals(key)) {
                return hashValue;
            }
            hashValue = (hashValue + 1) % capacity;
            
            if (hashValue == originalHash) {
                break;
            }
        }
        return -1; // Not found
    }
    
    // Display hash table
    public void display() {
        System.out.println("\nHash Table Contents:");
        System.out.println("====================");
        for (int i = 0; i < capacity; i++) {
            if (isOccupied[i]) {
                System.out.printf("Index %d: %s\n", i, table[i]);
            } else {
                System.out.printf("Index %d: [EMPTY]\n", i);
            }
        }
        System.out.println("Load Factor: " + size + "/" + capacity + " = " + 
                          String.format("%.2f", (double)size/capacity));
    }

    public static void main(String[] args) {
        System.out.println("HASH TABLE WITH LINEAR PROBING");
        System.out.println("==============================\n");
        
        HashTableLinearProbing hashTable = new HashTableLinearProbing(8);
        
        String[] data = {"Anting", "Baju", "Celana", "Gelas", 
                        "Gunting", "Handphone", "Buku", "Garpu"};
        
        // Insert semua data
        System.out.println("PROSES INSERT:");
        System.out.println("==============");
        for (String item : data) {
            hashTable.insert(item);
        }
        
        // Display final table
        hashTable.display();
    }
}

