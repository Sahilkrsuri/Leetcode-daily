class Solution {
    public String reverseStr(String s, int k) {
        char[] str = s.toCharArray();
        for(int i = 0; i < str.length; i += 2*k) {
            int j = Math.min(i + k - 1, str.length - 1);
            reverse(str, i, j);
        }
        return String.valueOf(str);
    }
    public void reverse(char[] str, int i, int j) {
        while(i < j) {
            char temp = str[i];
            str[i] = str[j];
            str[j] = temp;
            i++;
            j--;
        }
    }
}