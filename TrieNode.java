public class TrieNode {
    TrieNode[] children;
    boolean isEndOfWord;
    public TrieNode() {
        isEndOfWord = false;
        children = new TrieNode[26];
    }
    static void insert(TrieNode root, String key) {
        TrieNode curr = root;
        for (char c : key.toCharArray()) {
            if (curr.children[c - 'a'] == null) {
                TrieNode newNode = new TrieNode();
                curr.children[c - 'a'] = newNode;
            }

            curr = curr.children[c - 'a'];
        }
        curr.isEndOfWord = true;
    }
    static boolean search(TrieNode root, String key)
    {
        TrieNode curr = root;
        for (char c : key.toCharArray()) {

            if (curr.children[c - 'a'] == null)
                return false;

            curr = curr.children[c - 'a'];
        }
        return curr.isEndOfWord;
    }
    boolean isPrefix(TrieNode root, String key)
    {
        TrieNode current = root;
        for (char c : key.toCharArray()) {
            int index = c - 'a';
            if (current.children[index] == null) {
                return false;
            }
            current = current.children[index];
        }

        return true;
    }
}
