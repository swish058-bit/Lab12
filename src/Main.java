import java.util.ArrayList;
import java.util.Random;
public class BSTExperiment {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000};
        int trials = 10;
        int K = 100000;
        Random rand = new Random();
        for (int n : sizes) {
            double totalHeight = 0;
            double totalAvgFind = 0;
            for (int t = 0; t < trials; t++) {
                BST tree = new BST();
                ArrayList<Integer> values = new ArrayList<>();
                for (int i = 0; i < n; i++) {
                    int value = rand.nextInt(K) + 1;
                    values.add(value);
                    tree.insert(value);
                }
                totalHeight += tree.getHeight();
                int nodeVisits = 0;
                for (int value : values) {
                    nodeVisits += tree.findCount(value);
                }
                double avgFind = (double) nodeVisits / values.size();
                totalAvgFind += avgFind;
            }
            System.out.println("N = " + n);
            System.out.printf("Average Height: %.2f%n",
                    totalHeight / trials);
            System.out.printf("Average Nodes per Find: %.2f%n%n",
                    totalAvgFind / trials);
        }
        https://github.com/swish058-bit/Lab-10.git
    }
}
class Node {
    int value;
    Node left;
    Node right;
    public Node(int value) {
        this.value = value;
    }
}
class BST {
    private Node root;
    public void insert(int value) {
        root = insertRecursive(root, value);
    }
    private Node insertRecursive(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = insertRecursive(node.left, value);
        } else {
            node.right = insertRecursive(node.right, value);
        }
        return node;
    }
    public int getHeight() {
        return height(root);
    }
    private int height(Node node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }
    public int findCount(int value) {
        Node current = root;
        int count = 0;
        https://github.com/swish058-bit/Lab-10.git
        while (current != null) {
            count++;
            if (value == current.value) {
                return count;
            }
            if (value < current.value) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return count;
    }
