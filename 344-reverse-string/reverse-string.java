class Solution {
    public void reverseString(char[] s) {
        int start = 0 , end = s.length-1;
        while(start<end){
            int num1 = s[start] , num2 = s[end];
            num1 = num1 + num2;
            num2 = num1- num2;
            num1 = num1 - num2;
            s[start] = (char)num1;
            s[end] = (char)num2;
            start++;
            end--;
        }
    }
}