class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer , Integer> mp = new HashMap<>();
        for(int i = 0; i < nums.length; i++)
            mp.put(nums[i], i);

        for(int i = 0; i < operations.length; i++){
            if(mp.containsKey(operations[i][0])){
                int index = mp.get(operations[i][0]);
                mp.remove(operations[i][0]);
                mp.put(operations[i][1], index);
            }
        }

        for(Map.Entry<Integer, Integer> i : mp.entrySet()){
            int k = i.getKey(), v = i.getValue();
            nums[v] = k;
        }
        return nums;
    }
}