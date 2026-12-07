class Solution {
    public int minimumBuckets(String hamsters) {
        int res = 0;
        StringBuilder s = new StringBuilder(hamsters);
        if(s.length() == 1 && s.charAt(0) == '.') return 0;
        if (s.length() <= 1)
            return -1;
        if (s.charAt(0) == 'H' && s.charAt(1) == 'H')
            return -1;
        if (s.charAt(s.length() - 1) == 'H' && s.charAt(s.length() - 2) == 'H')
            return -1;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'H') {
                if (i + 1 < s.length() && s.charAt(i + 1) == 'F')
                    continue;
                if (i - 1 >= 0 && s.charAt(i - 1) == 'F')
                    continue;
                if (i + 1 < s.length() && i - 1 >= 0 && s.charAt(i - 1) == 'H' && s.charAt(i + 1) == 'H')
                    return -1;
                if (i + 1 < s.length() && s.charAt(i + 1) == '.') {
                    s.setCharAt(i + 1, 'F');
                    res++;
                } else if (i - 1 >= 0 && s.charAt(i - 1) == '.') {
                    s.setCharAt(i - 1, 'F');
                    res++;
                }
            }
        }
        return res;
    }
}