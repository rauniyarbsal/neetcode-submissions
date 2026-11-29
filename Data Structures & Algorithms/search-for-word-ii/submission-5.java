class Solution {
    TrieNode root = new TrieNode();

    static class TrieNode{
        TrieNode []children = new TrieNode[26];
        String word = null; 

    }

    public void insert(String []words){
        for(String word: words){
            TrieNode curr = root;

            for(char ch: word.toCharArray()){
                int idx = ch - 'a';

                if(curr.children[idx] == null){
                    curr.children[idx] = new TrieNode();

                }

                curr = curr.children[idx];
            }

            curr.word = word;
        }
    }

    public List<String> findWords(char[][] board, String[] words) {
        List<String> ans = new ArrayList<>();

        insert(words);

        for(int i=0; i < board.length; i++){
            for(int j=0; j < board[0].length; j++){

                searchChar(board, i , j, root, ans);
            }
        }

        return ans;
    }

    public void searchChar(char [][]board, int row, int col, TrieNode curr, List<String> ans){
        if(row < 0 || col < 0 || row >= board.length || col >= board[0].length) return;

        char ch = board[row][col];

        if(ch == '#') return;

        int idx = ch - 'a';

        if(curr.children[idx] == null) return;

        TrieNode next = curr.children[idx];

        if(next.word != null){
            ans.add(next.word);

            next.word = null;
        }

        board[row][col] = '#';

        // Explore 4 directions
        searchChar(board, row - 1, col, next, ans);
        searchChar(board, row + 1, col, next, ans);
        searchChar(board, row, col - 1, next, ans);
        searchChar(board, row, col + 1, next, ans);

        // Backtrack
        board[row][col] = ch;
    }
}
