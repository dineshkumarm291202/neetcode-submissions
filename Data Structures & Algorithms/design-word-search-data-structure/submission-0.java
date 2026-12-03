class WordDictionary {
    Node root;
    class Node{
        HashMap<Character,Node> map;
        boolean isEnd;
        Node(){
            map = new HashMap<>();
            isEnd = false;
        }
    }
    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node temp = root;
        int n = word.length();
        for(int i=0;i<n;i++){
            char ch = word.charAt(i);
            if(!temp.map.containsKey(ch)){
                temp.map.put(ch,new Node());
            }
            temp=temp.map.get(ch);
        }
        temp.isEnd=true;
    }

public boolean search(String word) {
    return dfs(root, word, 0);
}

private boolean dfs(Node node, String word, int index) {

    if (index == word.length()) {
        return node.isEnd;
    }

    char ch = word.charAt(index);

    if (ch == '.') {

        for (Node child : node.map.values()) {

            if (dfs(child, word, index + 1)) {
                return true;
            }
        }

        return false;
    }

    if (!node.map.containsKey(ch)) {
        return false;
    }

    return dfs(node.map.get(ch), word, index + 1);
}

}
