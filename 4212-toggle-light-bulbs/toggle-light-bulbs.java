class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for(int i =0;i<bulbs.size();i++){
            int bulb = bulbs.get(i);
            map.put(bulb,map.getOrDefault(bulb,0)+1);
        }
        for(int e: map.keySet()){
            if(map.get(e)%2!=0){
                ans.add(e);
            }
        }
        Collections.sort(ans);
        return ans;
    }
}