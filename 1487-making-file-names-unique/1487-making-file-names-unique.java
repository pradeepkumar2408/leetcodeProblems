class Solution {
    public String[] getFolderNames(String[] names) {
        Map<String, Integer> mp = new HashMap<>();
        String[] res = new String[names.length];
        for(int i = 0; i < names.length; i++){
            if(!mp.containsKey(names[i])){
                mp.put(names[i], 1);
                res[i] = names[i];
            }else{
                int k = mp.get(names[i]);
                StringBuilder ans = new StringBuilder(names[i]);
                ans.append("("+k+")");
                
                while(mp.containsKey(ans.toString())){
                    k++;
                    ans =new StringBuilder(names[i] + "("+k+")");
                }
                mp.put(ans.toString(), 1);
                mp.put(names[i], k);
                res[i] = ans.toString();
            }
        }
        return res;
    }
}