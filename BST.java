class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class BST {

    static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }

        if (val < root.data)
            if(root.left == null) root.left = new Node(val);
            else insert(root.left, val);
        else{
            if(root.right == null) root.right = new Node(val);
            else insert(root.right, val);
        }
        return root;
    }


    // L N R
    static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // N L R
    static void preorder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // L R N
    static void postorder(Node root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    static boolean search(Node root, int key) {
        if (root == null) return false;

        if (root.data == key) return true;

        else if (key < root.data)
            return search(root.left, key);
        else
            return search(root.right, key);
    }

    static Node delete(Node root, int key) {
        if(root == null) return null;
    
        if(key < root.data)
            root.left = delete(root.left, key);
        else if(key > root.data)
            root.right = delete(root.right, key);
        else { // root == key
            if(root.left == null) return root.right;
            if(root.right == null) return root.left;
    
            root.data = findMin(root.right);
            root.right = delete(root.right, root.data);
        }
        return root;
    }

    static int findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root.data;
    }

    static int findMax(Node root) {
        while (root.right != null)
            root = root.right;
        return root.data;
    }

    static int height(Node root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    // 🔹 Count Total Nodes
    static int countNodes(Node root) {
        if (root == null)
            return 0;

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    static int countLeafNodes(Node root) {
        if (root == null)
            return 0;

        if (root.left == null && root.right == null)
            return 1;

        return countLeafNodes(root.left) + countLeafNodes(root.right);
    }



    public static void main(String[] args) {

        int[] elements = {50, 30, 70, 20, 40, 60, 80};
        Node root = null;

        // Inserting elements
        for (int x : elements) {
            root = insert(root, x);
        }

        // All Traversals
        System.out.print("Inorder Traversal: ");
        inorder(root);    
        System.out.println();

        System.out.print("Preorder Traversal: ");
        preorder(root);
        System.out.println();

        System.out.print("Postorder Traversal: ");
        postorder(root);
        System.out.println();

        // Searching Element 60
        int target = 60;
        System.out.println("Search " + target + ": " + search(root, target));

        // Deleting 80
        System.out.println("Deleting 80...");
        root = delete(root, 80);

        System.out.print("Inorder After Deletion: ");
        inorder(root);
        System.out.println();
        
        
        System.out.print("Minimum = " + findMin(root));
        System.out.println();
        System.out.print("Maximum = " + findMax(root));
        
        System.out.println();
        System.out.println("Total Nodes = " + countNodes(root));
        System.out.println("Leaf Nodes = " + countLeafNodes(root));


    }
    
}
