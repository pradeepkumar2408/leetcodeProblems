class Solution {
    public int[] sumZero(int n) {
        int[] arr = new int[n];
        int i = 0;
        if(n % 2 == 1){
            arr[i++] = 0;
        }
        int temp = n;
        for( ; i < n; i+= 2){
            arr[i] = temp;
            arr[i + 1] = (-temp);
            temp--;
        }
        return arr;
    }
}