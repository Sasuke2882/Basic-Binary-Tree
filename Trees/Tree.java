package Trees;
import java.util.ArrayList;
import java.util.List;
public class Tree {
	static class Node{
		int val;
		Node left;
		Node right;
		public Node(int val) {
			this.val=val;
			this.left=null;
			this.right=null;
		}
	}
	public static void preOrder(Node node,List<Integer> res) {
		if(node==null) return;
		res.add(node.val);
		preOrder(node.left,res);
		preOrder(node.right,res);
	}
	public static void inOrder(Node node,List<Integer> res) {
		if(node==null) return;
		inOrder(node.left,res);
		res.add(node.val);
		inOrder(node.right,res);
	}
	public static void postOrder(Node node,List<Integer> res) {
		if(node==null) return;
		postOrder(node.left,res);
		postOrder(node.right,res);
		res.add(node.val);
	}
	public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        
        List<Integer> res = new ArrayList<>();
        preOrder(root, res);
        System.out.println("Pre:" + res);

        res.clear();
        inOrder(root, res);
        System.out.println("In:" + res);

        res.clear();
        postOrder(root, res);
        System.out.println("Post:" + res);
    }
}
