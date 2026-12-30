class Solution {
    public int longestPalindrome(String s) {
        char ch[] = s.toCharArray();
        int n = ch.length;
        int length = 0;
        int count[][] = new int[256][1];
        for (int i = 0; i < n; i++) {
            int temp = ch[i];
            count[temp][0] = 0;
        }
        for (int i = 0; i < n; i++) {
            int temp = ch[i];
            count[temp][0]++;
        }
         for (int i = 0; i < count.length; i++) {
            int occurence = count[i][0];
            if (occurence%2==0) {
                length+=occurence;
            }
            else{
                length+=occurence-1;
                count[i][0]-=occurence-1;
            }
        }
        for (int i = 0; i < count.length; i++) {
            int occurence = count[i][0];
            if (occurence==1) {
                length+=1;
                break;
            }
        }
        return length;
    }
}