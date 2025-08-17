// TreeNode class untuk BST
class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;
    
    public TreeNode(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

// Binary Search Tree class
class BinarySearchTree {
    private TreeNode root;
    
    public BinarySearchTree() {
        this.root = null;
    }
    
    // Public method untuk insert
    public void insert(int data) {
        root = insertRec(root, data);
    }
    
    // Private recursive method untuk insert
    private TreeNode insertRec(TreeNode node, int data) {
        // Base case: jika node null, buat node baru
        if (node == null) {
            System.out.println("Inserting: " + data);
            return new TreeNode(data);
        }
        
        // Jika data sudah ada (duplicate), tidak diinsert
        if (data == node.data) {
            System.out.println("Duplicate found: " + data + " - tidak diinsert");
            return node;
        }
        
        // Recursive case: insert ke subtree yang tepat
        if (data < node.data) {
            node.left = insertRec(node.left, data);
        } else {
            node.right = insertRec(node.right, data);
        }
        
        return node;
    }
    
    // Public method untuk search
    public boolean search(int data) {
        return searchRec(root, data);
    }
    
    // Private recursive method untuk search
    private boolean searchRec(TreeNode node, int data) {
        if (node == null) {
            return false;
        }
        
        if (data == node.data) {
            return true;
        }
        
        if (data < node.data) {
            return searchRec(node.left, data);
        } else {
            return searchRec(node.right, data);
        }
    }
    
    // In-order traversal (Left-Root-Right) - menghasilkan urutan terurut
    public void inOrderTraversal() {
        System.out.print("In-order: ");
        inOrderRec(root);
        System.out.println();
    }
    
    private void inOrderRec(TreeNode node) {
        if (node != null) {
            inOrderRec(node.left);
            System.out.print(node.data + " ");
            inOrderRec(node.right);
        }
    }
    
    // Pre-order traversal (Root-Left-Right)
    public void preOrderTraversal() {
        System.out.print("Pre-order: ");
        preOrderRec(root);
        System.out.println();
    }
    
    private void preOrderRec(TreeNode node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preOrderRec(node.left);
            preOrderRec(node.right);
        }
    }
    
    // Post-order traversal (Left-Right-Root)
    public void postOrderTraversal() {
        System.out.print("Post-order: ");
        postOrderRec(root);
        System.out.println();
    }
    
    private void postOrderRec(TreeNode node) {
        if (node != null) {
            postOrderRec(node.left);
            postOrderRec(node.right);
            System.out.print(node.data + " ");
        }
    }
    
    // Method untuk mendapatkan tinggi tree
    public int getHeight() {
        return getHeightRec(root);
    }
    
    private int getHeightRec(TreeNode node) {
        if (node == null) {
            return 0;
        }
        
        int leftHeight = getHeightRec(node.left);
        int rightHeight = getHeightRec(node.right);
        
        return Math.max(leftHeight, rightHeight) + 1;
    }
    
    // Method untuk menghitung jumlah node
    public int countNodes() {
        return countNodesRec(root);
    }
    
    private int countNodesRec(TreeNode node) {
        if (node == null) {
            return 0;
        }
        
        return 1 + countNodesRec(node.left) + countNodesRec(node.right);
    }
    
    // Method untuk mencari nilai minimum
    public int findMin() {
        if (root == null) {
            throw new RuntimeException("Tree kosong!");
        }
        
        TreeNode current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.data;
    }
    
    // Method untuk mencari nilai maksimum
    public int findMax() {
        if (root == null) {
            throw new RuntimeException("Tree kosong!");
        }
        
        TreeNode current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }
    
    // Method untuk menampilkan tree secara visual (sederhana)
    public void displayTree() {
        System.out.println("Struktur Tree:");
        displayTreeRec(root, "", true);
    }
    
    private void displayTreeRec(TreeNode node, String prefix, boolean isLast) {
        if (node != null) {
            System.out.println(prefix + (isLast ? "└── " : "├── ") + node.data);
            
            if (node.left != null || node.right != null) {
                if (node.left != null) {
                    displayTreeRec(node.left, prefix + (isLast ? "    " : "│   "), node.right == null);
                }
                if (node.right != null) {
                    displayTreeRec(node.right, prefix + (isLast ? "    " : "│   "), true);
                }
            }
        }
    }
}

// Main class untuk testing
public class BinarySearchTreeDemo {
    public static void main(String[] args) {
        System.out.println("BINARY SEARCH TREE IMPLEMENTATION");
        System.out.println("=================================\n");
        
        BinarySearchTree bst = new BinarySearchTree();
        
        int[] data = {20, 17, 12, 14, 27, 9, 23, 20, 21, 27};
        
        System.out.println("Data yang akan diinsert: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]);
            if (i < data.length - 1) System.out.print(", ");
        }
        System.out.println("\n");
        
        // Insert semua data
        System.out.println("PROSES INSERT:");
        System.out.println("==============");
        for (int value : data) {
            bst.insert(value);
        }
        
        System.out.println("===================");
        
        // Tampilkan struktur tree
        bst.displayTree();
        System.out.println();
        
        // Tampilkan berbagai traversal
        System.out.println("TRAVERSAL METHODS:");
        System.out.println("==================");
        bst.inOrderTraversal();   // Akan menghasilkan urutan terurut
        bst.preOrderTraversal();  // Root-Left-Right
        bst.postOrderTraversal(); // Left-Right-Root
        System.out.println();
        
        // Informasi tree
        System.out.println("INFORMASI TREE:");
        System.out.println("===============");
        System.out.println("Tinggi tree: " + bst.getHeight());
        System.out.println("Jumlah node: " + bst.countNodes());
        System.out.println("Nilai minimum: " + bst.findMin());
        System.out.println("Nilai maksimum: " + bst.findMax());
        System.out.println();
        
        // Testing search
        System.out.println("TESTING SEARCH:");
        System.out.println("===============");
        int[] searchValues = {20, 15, 23, 30, 9};
        for (int value : searchValues) {
            boolean found = bst.search(value);
            System.out.println("Search " + value + ": " + (found ? "FOUND" : "NOT FOUND"));
        }
        System.out.println();
    }
}