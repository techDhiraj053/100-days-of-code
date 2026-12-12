class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int sum = 0;
        int low = 0;
        int high = k-1;
        for(int i =0;i<=high;i++){
            sum += arr[i];
        }
        int res = sum;
        low = 1;
        high = k;
        while(high<arr.length){
            sum = sum - arr[low-1] + arr[high];
            res = Math.max(res,sum);
            high++;
            low++;
        }
        return res;
        }
}