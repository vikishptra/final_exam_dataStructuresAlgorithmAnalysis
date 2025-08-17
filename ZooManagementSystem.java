// parent class Animal
abstract class Animal {
    // encapsulation
    private String name;
    private int age;
    private String habitat;
    
    // constructor
    public Animal(String name, int age, String habitat) {
        this.name = name;
        this.age = age;
        this.habitat = habitat;
    }
    
    // getter methods
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public String getHabitat() {
        return habitat;
    }
    
    // setter methods
    public void setName(String name) {
        this.name = name;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }
    
    // abstract method untuk polymorphism
    public abstract void displayFoodInfo();
    
    // method untuk semua hewan
    public void displayBasicInfo() {
        System.out.println("Nama: " + name);
        System.out.println("Umur: " + age + " tahun");
        System.out.println("Habitat: " + habitat);
    }
}

// Child class Herbivore (Hewan Pemakan Tumbuhan)
class Herbivore extends Animal {
    private String favoriteFood;
    
    public Herbivore(String name, int age, String habitat, String favoriteFood) {
        super(name, age, habitat); // Inheritance: memanggil constructor parent
        this.favoriteFood = favoriteFood;
    }
    
    public String getFavoriteFood() {
        return favoriteFood;
    }
    
    public void setFavoriteFood(String favoriteFood) {
        this.favoriteFood = favoriteFood;
    }
    
    // Polymorphism: override method dari parent class
    @Override
    public void displayFoodInfo() {
        System.out.println("=== INFORMASI HEWAN HERBIVORA ===");
        displayBasicInfo();
        System.out.println("Jenis Makanan: Tumbuhan");
        System.out.println("Makanan Favorit: " + favoriteFood);
        System.out.println("Cara Makan: Mengunyah daun dan rumput dengan gigi geraham yang kuat");
        System.out.println("================================");
    }
}

// Child class Carnivore (Hewan Pemakan Daging)
class Carnivore extends Animal {
    private String huntingStyle;
    
    public Carnivore(String name, int age, String habitat, String huntingStyle) {
        super(name, age, habitat); // Inheritance: memanggil constructor parent
        this.huntingStyle = huntingStyle;
    }
    
    public String getHuntingStyle() {
        return huntingStyle;
    }
    
    public void setHuntingStyle(String huntingStyle) {
        this.huntingStyle = huntingStyle;
    }
    
    // Polymorphism: override method dari parent class
    @Override
    public void displayFoodInfo() {
        System.out.println("=== INFORMASI HEWAN KARNIVORA ===");
        displayBasicInfo();
        System.out.println("Jenis Makanan: Daging");
        System.out.println("Gaya Berburu: " + huntingStyle);
        System.out.println("Cara Makan: Merobek daging dengan gigi taring yang tajam");
        System.out.println("================================");
    }
}

// Main class untuk testing
public class ZooManagementSystem {
    public static void main(String[] args) {
        System.out.println("SISTEM MANAJEMEN HEWAN KEBUN BINATANG");
        System.out.println("=====================================\n");
        
        // Membuat objek hewan herbivora
        Herbivore gajah = new Herbivore("Gajah Sumatra", 15, "Savana", "Daun pisang");
        Herbivore zebra = new Herbivore("Zebra", 8, "Padang rumput", "Rumput hijau");
        
        // Membuat objek hewan karnivora
        Carnivore harimau = new Carnivore("Harimau Sumatra", 12, "Hutan tropis", "Berburu sendirian");
        Carnivore singa = new Carnivore("Singa", 10, "Savana", "Berburu berkelompok");
        
        // Polymorphism: array of Animal dapat menampung berbagai jenis hewan
        Animal[] animals = {gajah, zebra, harimau, singa};
        
        // Menampilkan informasi semua hewan menggunakan polymorphism
        for (Animal animal : animals) {
            animal.displayFoodInfo(); // Method yang sama, implementasi berbeda
            System.out.println();
        }
        
        // Demonstrasi encapsulation
        System.out.println("Nama gajah sebelum diubah: " + gajah.getName());
        gajah.setName("Gajah Asia"); // Mengubah nama melalui setter
        System.out.println("Nama gajah setelah diubah: " + gajah.getName());
    }
}