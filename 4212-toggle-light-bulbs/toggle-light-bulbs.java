class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();
        List<Integer> ans = new ArrayList<>();
        for(int i =0;i<bulbs.size();i++){
            int bulb = bulbs.get(i);
            if(set.contains(bulb)){
                set.remove(bulb);
            }else{
                set.add(bulb);
            }
        }
        for(int e:set){
           ans.add(e);
        }
        Collections.sort(ans);
        return ans;
    }
}