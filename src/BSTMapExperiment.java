import java.util.ArrayList;
import java.util.Random;
import java.util.TreeMap;

public class BSTMapExperiment {

    public static void main(String[] args) {

        int[] sizes = {1000, 10000, 100000};

        int trials = 10;
        int K = 1000000;

        Random rand = new Random();

        for (int n : sizes) {

            long totalBSTTime = 0;
            long totalMapTime = 0;

            for (int t = 0; t < trials; t++) {

                BST tree = new BST();
                TreeMap<Integer, Integer> map = new TreeMap<>();
                ArrayList<Integer> values = new ArrayList<>();

                for (int i = 0; i < n; i++) {

                    int value = rand.nextInt(K) + 1;
                    values.add(value);
                    tree.insert(value);
                    map.put(value, value);
                }

                long startBST = System.nanoTime();

                for (int value : values) {
                    tree.find(value);
                }

                long endBST = System.nanoTime();

                totalBSTTime += (endBST - startBST);


                long startMap = System.nanoTime();

                for (int value : values) {
                    map.get(value);
                }

                long endMap = System.nanoTime();
                totalMapTime += (endMap - startMap);
            }

            double avgBSTTime = totalBSTTime / (double) trials;
            double avgMapTime = totalMapTime / (double) trials;

            System.out.println("--------------------------------");
            System.out.println("N = " + n);
            System.out.printf("Average BST Find Time: %.0f ns%n", avgBSTTime);
            System.out.printf("Average TreeMap Get Time: %.0f ns%n", avgMapTime);
            System.out.println();
        }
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
        }
        else {
            node.right = insertRecursive(node.right, value);
        }
        return node;
    }


    public boolean find(int value) {

        Node current = root;

        while (current != null) {

            if (value == current.value) {
                return true;
            }
            if (value < current.value) {
                current = current.left;
            }
            else {
                current = current.right;
            }
        }

        return false;
    }

    public int getHeight() {
        return height(root);
    }

    private int height(Node node) {

        if (node == null) {
            return -1;
        }

        return 1 + Math.max(
                height(node.left),
                height(node.right));
    }
}