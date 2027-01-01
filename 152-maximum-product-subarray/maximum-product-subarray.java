class Solution {
    public int maxProduct(int[] nums) {
        int n= nums.length;
        int leftP=1;
        int rightP=1;
        int ans =nums[0];
        for(int i=0;i<n;i++){
            if(leftP==0){
                leftP=1;
            }
            if(rightP==0){
                rightP=1;
            }

            leftP*=nums[i];
            rightP*=nums[n-1-i];

            ans= Math.max(ans,Math.max(leftP,rightP));
        }
        return ans;
    }
}