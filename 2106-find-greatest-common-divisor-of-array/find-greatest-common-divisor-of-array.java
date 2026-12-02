class Solution {
    public int findGCD(int[] nums) {
        int max= Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max)max = nums[i];
            if(nums[i]<min)min = nums[i];
        }
        return gcd(min, max);
    }
    public int gcd(int i, int j){
        int a= i;
        int b=j;
        while(b!=0){
            int temp = a%b;
            a=b;
            b=temp;
        }
        return a;
    }
}