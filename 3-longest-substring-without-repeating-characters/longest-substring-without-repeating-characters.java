class Solution {
    public int lengthOfLongestSubstring(String s) {
        char ch[] = s.toCharArray();
      int count[][] = new int[256][1];
      for (int i = 0; i < count.length; i++) {
        count[i][0] = 0;
      }
      int n = ch.length;
      int start = 0 , end = 0;
      int length = 0;
      while (end<n&&start<=end) {
        int x = ch[end];
        while (count[x][0]!=0) {
            int temp = ch[start];
            count[temp][0] = 0;
            start++;
        }
        length = Math.max(length, end-start+1);
        count[x][0] = 1;
        end++;
      }
      return length;
    }
}