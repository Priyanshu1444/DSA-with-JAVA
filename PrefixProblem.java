public class PrefixProblem {
    // 1. Made Node class static so it can be used in static variables/methods
    static class Node {
        Node[] children = new Node[26];
        boolean eow = false;
        int freq;

        public Node() {
            for(int i = 0; i < children.length; i++) {
                children[i] = null;
            }
            freq = 1;
        }
    }

    public static Node root = new Node();

    public static void insert(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null) {
                curr.children[idx] = new Node();
            } else {
                curr.children[idx].freq++;
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }
    
    // 2. Updated signature to accept the current Node instead of hardcoding root
    public static void findPrefix(Node curr, String ans) {  //O(L)  longest word
        if(curr == null) {
            return;
        }

        // Base Case: If frequency is 1, this path is unique. Print prefix and stop.
        if(curr.freq == 1) {
            System.out.println(ans);
            return;
        }

        // Traverse all possible children paths
        for(int i = 0; i < curr.children.length; i++) {
            if(curr.children[i] != null) {
                findPrefix(curr.children[i], ans + (char)(i + 'a'));
            }
        }
    }

    public static void main(String[] args) {
        String arr[] = {"zebra", "dog", "duck", "dove"};
        for(int i = 0; i < arr.length; i++) {
            insert(arr[i]);
        }

        root.freq = -1; // Standard practice to prevent root from triggering freq == 1
        findPrefix(root, "");
    }
}
