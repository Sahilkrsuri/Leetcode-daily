class Solution {
    public int[] closestPrimes(int left, int right) {
        boolean[] isComposit = new boolean[right+1];
        isComposit[0]=true;
        isComposit[1]=true;
        int num1=-1;
        int num2=-1;
        int min = Integer.MAX_VALUE;
        
        for(int i =2;i*i<=right;i++){
            if(!isComposit[i]){
                for(int j =i;i*j<=right;j++){
                    isComposit[i*j]=true;
                }
            }
        }
        
        int j =left;
        while(j<=right && isComposit[j]){
            j++;
        }
        int i=j;
        while(j<right){
            if(!isComposit[++j]){
                if(j-i<min){
                    num1=i;
                    num2=j;
                    min=j-i;
                }
                i=j;
            }
        }
        int[] ans = new int[2];
        ans[0]=num1;
        ans[1]=num2;
        return ans;
    }
}