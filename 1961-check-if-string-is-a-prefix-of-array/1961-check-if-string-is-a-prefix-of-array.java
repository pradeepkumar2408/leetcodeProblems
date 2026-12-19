class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder ans = new StringBuilder();
        for(int i = 0; i < words.length; i++){
            ans.append(words[i]);
            if(ans.length() >= s.length()){
                if(ans.toString().equals(s))
                    return true;
                return false;
            }
        }
        return false;
    }
}