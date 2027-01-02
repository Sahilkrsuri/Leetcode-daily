class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] ans= {-1,-1};
        int n = numbers.length;
        int i=0;
        int j=n-1;
        while(i<j){
            int sum = numbers[i]+numbers[j];
            if(sum<target) i++;
            else if(sum>target) j--;
            else{
                //i+1 because we have to return according to 1 indexed array 
                ans[0]=i+1;
                ans[1]=j+1;
                break;
            }
        }
        return ans; 
    }
}