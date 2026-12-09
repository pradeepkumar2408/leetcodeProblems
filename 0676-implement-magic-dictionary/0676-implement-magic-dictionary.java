class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEnd;
}

class MagicDictionary {
    TrieNode root;

    public MagicDictionary() {
        root = new TrieNode();
    }

    public void insert(String s) {
        TrieNode current = root;
        for (char ch : s.toCharArray()) {
            int index = ch - 'a';
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }
            current = current.children[index];
        }
        current.isEnd = true;
    }

    public void buildDict(String[] dictionary) {
        for (int i = 0; i < dictionary.length; i++)
            insert(dictionary[i]);
    }

    public boolean find(int index, int change, String s, TrieNode root) {
        if (root == null || change < 0)
            return false;

        if (index == s.length()) {
            return change == 0 && root.isEnd;
        }

        char ch = s.charAt(index);
        int in = ch - 'a';
        for (int i = 0; i < 26; i++) {
            if (root.children[i] == null)
                continue;
            if (i == in) {
                if (find(index + 1, change, s, root.children[i]))
                return true;
            } else {
                if (change > 0 && find(index + 1, change - 1, s, root.children[i]))
                return true;
            }
        }
        return false;
    }

    public boolean search(String searchWord) {
        return find(0, 1, searchWord, root);
    }
}

/**
 * Your MagicDictionary object will be instantiated and called as such:
 * MagicDictionary obj = new MagicDictionary();
 * obj.buildDict(dictionary);
 * boolean param_2 = obj.search(searchWord);
 */