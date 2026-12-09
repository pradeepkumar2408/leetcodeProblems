class TrieNode{
    TrieNode[] children = new TrieNode[26];
    boolean isEnd;
}
class WordDictionary {
    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }
    
    public void addWord(String word) {
        TrieNode current = root;
        for(char ch : word.toCharArray()){
            int index = ch - 'a';
            if(current.children[index] == null)
                current.children[index] = new TrieNode();
            current = current.children[index];
        }
        current.isEnd = true;
    }
    
    public boolean find(int index, String word, TrieNode root){
        if(root == null) return false;
        if(index == word.length())
            return root.isEnd;

        char ch = word.charAt(index);
        int in = ch - 'a';
        if(ch != '.' && root.children[in] != null){
            if(find(index + 1, word, root.children[in]))
                return true;
        }else{
            for(int i = 0; i < 26; i++){
                if(ch == '.' && root.children[i] != null){
                    if(find(index + 1, word, root.children[i]))
                        return true;
                }
            }
        }
        return false;
    }
    public boolean search(String word) {
        return find(0, word, root);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */