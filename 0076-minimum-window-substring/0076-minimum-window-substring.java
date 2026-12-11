class Solution {
    public String minWindow(String s, String t) {

        Map<Character, Integer> tmp = new HashMap<>();
        Map<Character, Integer> smp = new HashMap<>();

        for(char ch : t.toCharArray())
            tmp.put(ch, tmp.getOrDefault(ch, 0) + 1);

        int left = 0, rl = 0, rr = 0;
        int res = Integer.MAX_VALUE;
        int count = 0;

        for(int right = 0; right < s.length(); right++){

            char ch = s.charAt(right);

            if(tmp.containsKey(ch)){
                smp.put(ch, smp.getOrDefault(ch, 0) + 1);

                if(smp.get(ch).equals(tmp.get(ch)))
                    count++;
            }

            while(count == tmp.size()){

                if(res > right - left + 1){
                    res = right - left + 1;
                    rl = left;
                    rr = right;
                }

                char leftChar = s.charAt(left);

                if(tmp.containsKey(leftChar)){

                    if(smp.get(leftChar).equals(tmp.get(leftChar)))
                        count--;

                    if(smp.get(leftChar) == 1)
                        smp.remove(leftChar);
                    else
                        smp.put(leftChar, smp.get(leftChar) - 1);
                }

                left++;
            }
        }

        return res == Integer.MAX_VALUE
                ? ""
                : s.substring(rl, rr + 1);
    }
}