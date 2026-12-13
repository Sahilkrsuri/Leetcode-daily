class Solution {
    public long maxProduct(int[] nums) {
        long max = Long.MIN_VALUE;
        long smax= Long.MIN_VALUE;

        for(int i =0;i<nums.length;i++){
            long n= Math.abs(nums[i]);
            if(n>max){
                smax=max;
                max=n;
            }
            else if(n>smax){
                smax=n;
            }
        }
        return max*smax*100000L;
    }
}