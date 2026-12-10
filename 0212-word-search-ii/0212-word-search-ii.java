class TrieNode{
    TrieNode[] children = new TrieNode[26];
    boolean isEnd;
}
class Solution {
    TrieNode root = new TrieNode();

    public void insert(String s){
        TrieNode current = root;
        for(char ch : s.toCharArray()){
            int index = ch - 'a';
            if(current.children[index] == null)
                current.children[index] = new TrieNode();
            current = current.children[index];
        }
        current.isEnd = true;
    }
    List<String> res = new ArrayList<>();
    public boolean dfs(int i, int j, TrieNode root, char[][] board, boolean[][] vis, String s, int m, int n){
        if(root == null) return false;
        if(root.isEnd){
            res.add(s);
            root.isEnd = false;
        }

        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, 1, 0, -1};
        vis[i][j] = true;
        for(int l = 0; l < 4; l++){
            int ci = i + dx[l], cj = j + dy[l];
            if(ci >= 0 && ci < m && cj >=0 && cj < n && !vis[ci][cj]){
                int index = board[ci][cj] - 'a';
                if(root.children[index] != null){
                    dfs(ci, cj, root.children[index], board, vis, s + (char)(index + 'a'), m, n);
                }
            }
        }
        vis[i][j] = false;
        return false;
    }
    public List<String> findWords(char[][] board, String[] words) {
        for(String s : words){
            insert(s);
        }
        int m = board.length, n = board[0].length;
       

        TrieNode current = root;
         boolean[][] vis = new boolean[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
               
                int index = board[i][j] - 'a';
                if(current.children[index] != null && !vis[i][j]){
                    dfs(i, j, current.children[index], board, vis, String.valueOf((char)(index + 'a')), m , n);
                }
            }
        }
        return res;
    }
}