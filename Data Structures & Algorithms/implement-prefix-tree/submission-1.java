

class PrefixTree {

    class Node {
        HashMap<Character, Node> map;
        boolean isEnd;

        Node() {
            map = new HashMap<>();
            isEnd = false;
        }
    }

    Node root;

    public PrefixTree() {
        root = new Node();
    }

    public void insert(String word) {

        Node current = root;

        for (int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);

            if (!current.map.containsKey(ch)) {
                current.map.put(ch, new Node());
            }

            current = current.map.get(ch);
        }

        current.isEnd = true;
    }

    public boolean search(String word) {

        Node current = root;

        for (int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);

            if (!current.map.containsKey(ch)) {
                return false;
            }

            current = current.map.get(ch);
        }

        return current.isEnd;
    }

    public boolean startsWith(String prefix) {

        Node current = root;

        for (int i = 0; i < prefix.length(); i++) {

            char ch = prefix.charAt(i);

            if (!current.map.containsKey(ch)) {
                return false;
            }

            current = current.map.get(ch);
        }

        return true;
    }
}
