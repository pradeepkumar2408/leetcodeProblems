
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Map<Character, Character>> mp = new HashMap<>();
        for(int i = 0; i < mappings.length; i++){
            if(!mp.containsKey(mappings[i][0]))
                mp.put(mappings[i][0], new HashMap<>());
            mp.get(mappings[i][0]).put(mappings[i][1], mappings[i][1]);
        }

        for(int i = 0; i <= s.length() - sub.length(); i++){
            int cnt = 0;
            for(int j = 0; j < sub.length(); j++){
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                if(a == b){
                    cnt++;
                    continue;
                }
                if(mp.containsKey(a) &&
                   mp.get(a).containsKey(b)){
                    cnt++;
                }
                if(cnt != j + 1)
                    break;
            }
            if(cnt == sub.length())
                return true;
        }
        return false;
    }
}
