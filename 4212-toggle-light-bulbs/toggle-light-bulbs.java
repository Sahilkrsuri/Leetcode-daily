class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[101];
        List<Integer> ans = new ArrayList<>();
        int n = bulbs.size();

        for(int i =0; i<n;i++){
            if(arr[bulbs.get(i)]) arr[bulbs.get(i)]=false;
            else arr[bulbs.get(i)]=true; 
        }
        for(int i =1; i<arr.length;i++){
            if(arr[i]) ans.add(i);
        }
        return ans;
    }
}