package Encapsulation;

public class Main {
	    public static void main(String[] args){
	        BinaryTree tree = new BinaryTree();
	        tree.insert(50);
	        tree.insert(30);
	        tree.insert(70);
	        tree.insert(20);
	        tree.insert(40);
	        tree.insert(60);
	        tree.insert(80);

	        // DFS Traversals
	        tree.preorder();
	        tree.inorder();
	        tree.postorder();


//	        PercentagetoCGPA calculator = new PercentagetoCGPA();
//	        System.out.println("My CGPA is: "+ String.format("%.2f", calculator.calculateCGPA(75)));
	    }
	}

