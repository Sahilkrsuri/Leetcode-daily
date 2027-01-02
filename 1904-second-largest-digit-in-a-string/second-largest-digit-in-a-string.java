class Solution {
    public int secondHighest(String s) {
        char max ='\u0000';
        char smax='\u0000'; 
        for(int i =0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                if(ch>max){
                    smax= max;
                    max=ch;
                }
                if(ch>smax && ch!= max){
                    smax=ch;
                }
            }
        }

        if(smax=='\u0000') return -1;
        return (int)smax-'0';
    }
}