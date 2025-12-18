package Encapsulation;

public class BinaryTree {

	    private TreeNode root;  // Encapsulated root node

	    // Constructor
	    public BinaryTree() {
	        this.root = null;
	    }

	    // Public method to insert data into the tree
	    public void insert(int data) {
	        root = insertRec(root, data);
	    }


	    private TreeNode insertRec(TreeNode node, int data) {
	        if (node == null) {
	            return new TreeNode(data);
	        }
	        if (data < node.data) {
	            node.left = insertRec(node.left, data);
	        } else if (data > node.data) {
	            node.right = insertRec(node.right, data);
	        }
	        return node; // unchanged node
	    }


	    public void preorder() {
	        System.out.print("Preorder: ");
	        preorderRec(root);
	        System.out.println();
	    }

	    private void preorderRec(TreeNode node) {
	        if (node != null) {
	            System.out.print(node.data + " ");
	            preorderRec(node.left);
	            preorderRec(node.right);
	        }
	    }


	    public void inorder() {
	        System.out.print("Inorder: ");
	        inorderRec(root);
	        System.out.println();
	    }

	    private void inorderRec(TreeNode node) {
	        if (node != null) {
	            inorderRec(node.left);
	            System.out.print(node.data + " ");
	            inorderRec(node.right);
	        }
	    }


	    public void postorder() {
	        System.out.print("Postorder: ");
	        postorderRec(root);
	        System.out.println();
	    }

	    private void postorderRec(TreeNode node) {
	        if (node != null) {
	            postorderRec(node.left);
	            postorderRec(node.right);
	            System.out.print(node.data + " ");
	        }
	    }
	}


