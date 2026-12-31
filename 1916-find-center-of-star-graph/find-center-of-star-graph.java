class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<edges.length;i++){
            for(int j = 0;j<edges[i].length;j++){
                int node = edges[i][j];
                map.put(node,map.getOrDefault(node,0)+1);
            }
        }
        for(int k: map.keySet()){
            if(map.get(k) == n){
                return k;
            }
        }
        return -1;

    }
}