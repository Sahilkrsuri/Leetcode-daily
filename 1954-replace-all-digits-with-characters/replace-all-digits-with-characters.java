class Solution {
    public String replaceDigits(String s) {
        char[] str = s.toCharArray();
        for(int i =0;i<str.length-1;i+=2){
            str[i+1]=(char)(str[i]+(str[i+1]-'0'));
        }
        return new String(str);
    }
}