class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] ans = {-1,-1};
        for(int i =0;i<nums.length;i++){
            int find= target-nums[i];
            if(map.containsKey(find)){
                ans[0]=map.get(find);
                ans[1]=i;
            }
            else{
                map.put(nums[i],i);
            }
        }
        return ans;
    }
}