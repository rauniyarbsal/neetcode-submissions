class PrefixTree {

    TrieNode root;

    static class TrieNode{
        TrieNode []children = new TrieNode[26];
        boolean isEnd = false;

    }

    public PrefixTree() {
        root = new TrieNode();

    }

    public void insert(String word) {
        TrieNode node = root;

        for(char ch: word.toCharArray()){
            int idx = ch - 'a';

            if(node.children[idx] == null){
                node.children[idx] = new TrieNode();

            }

            node = node.children[idx];
        }  

        node.isEnd = true; 

    }

    public boolean search(String word) {
        TrieNode curr = root;
        
        for(char ch: word.toCharArray()){
            int idx = ch - 'a';

            if(curr.children[idx] == null){
                return false;

            }

            curr = curr.children[idx];
        }

        return curr.isEnd;

    }

    public boolean startsWith(String prefix) {
        TrieNode curr = root;

        for(char ch: prefix.toCharArray()){
            int idx = ch - 'a';

            if(curr.children[idx] == null) return false;

            curr = curr.children[idx];
        }

        return true;
    }
}
