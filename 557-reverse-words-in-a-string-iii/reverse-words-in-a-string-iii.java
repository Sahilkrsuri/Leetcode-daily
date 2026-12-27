class Solution {
    public String reverseWords(String s) {
        char[] str= s.toCharArray();
        int i =0;
        int j =0;

        while(j<str.length){
            if(str[j]==' '){
                reverse(str,i,j-1);
                i=j+1;
            }
            j++;
        }
        reverse(str,i,str.length-1);

        return String.valueOf(str);
    }

    public void reverse(char[] str, int i, int j) {
        while (i < j) {
            char ch = str[i];
            str[i] = str[j];
            str[j] = ch;
            i++;
            j--;
        }

    }
}