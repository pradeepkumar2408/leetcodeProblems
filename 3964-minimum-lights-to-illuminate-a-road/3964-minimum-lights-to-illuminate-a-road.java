class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] prefix = new int[n];

        for (int i = 0; i < n; i++) {
            if (lights[i] != 0) {
                int before = Math.max(0, i - lights[i]), after = Math.min(n - 1, i + lights[i]);
                prefix[before]++;
                if (after + 1 < n)
                    prefix[after + 1]--;
            }
        }

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + prefix[i];

        }
        int res = 0;
        for (int i = 0; i < n; i++) {
                if(prefix[i] == 0){
                    if(i + 1 < n && prefix[i + 1] == 0){
                        prefix[i + 1] = 1;
                        if(i + 2 < n)
                        prefix[i + 2] = 1;
                    }
                    prefix[i] = 1;  
                    res++;
                }
        }
        return res;
    }
}