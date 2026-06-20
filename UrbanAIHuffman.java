import java.util.*;

// Huffman Node class
class HuffmanNode {
    int freq;
    String data;
    HuffmanNode left, right;

    // Constructor
    HuffmanNode(String data, int freq) {
        this.data = data;
        this.freq = freq;
        this.left = null;
        this.right = null;
    }
}

public class UrbanAIHuffman {

    // Comparator for Priority Queue
    static class NodeComparator implements Comparator<HuffmanNode> {
        @Override
        public int compare(HuffmanNode n1, HuffmanNode n2) {
            return Integer.compare(n1.freq, n2.freq);
        }
    }

    // Function to generate Huffman codes
    public static void printCodes(HuffmanNode root, String code) {

        if (root == null)
            return;

        // Leaf node condition
        if (root.left == null && root.right == null) {
            System.out.println(root.data + " : " + code);
            return;
        }

        // Traverse left = 0
        printCodes(root.left, code + "0");

        // Traverse right = 1
        printCodes(root.right, code + "1");
    }

    public static void main(String[] args) {

        // Smart city log tokens and frequencies
        String[] tokens = {
            "Signal Green",
            "Signal Red",
            "Signal Yellow",
            "Emergency Alert",
            "Maintenance Request",
            "Traffic Jam"
        };

        int[] freq = {45, 13, 12, 16, 9, 5};

        // Priority Queue
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(new NodeComparator());

        // Create leaf nodes
        for (int i = 0; i < tokens.length; i++) {
            pq.add(new HuffmanNode(tokens[i], freq[i]));
        }

        // Build Huffman Tree
        while (pq.size() > 1) {

            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();

            HuffmanNode merged =
                    new HuffmanNode("Internal", left.freq + right.freq);

            merged.left = left;
            merged.right = right;

            pq.add(merged);
        }

        // Root node
        HuffmanNode root = pq.poll();

        System.out.println("Huffman Codes for Smart City Logs:");
        printCodes(root, "");
    }
}