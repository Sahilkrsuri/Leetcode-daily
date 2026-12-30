class Solution {
    public String kthDistinct(String[] arr, int k) {
        for(int i =0;i<arr.length;i++){
            int count=1;
            if(arr[i]==null) continue;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i].equals(arr[j])){
                    count++;
                    arr[j]=null;
                }
            }
            if(count==1){
                k--;
            }
            if(k==0 && count==1){
                return arr[i];
            }
        }
        return "";
    }
}