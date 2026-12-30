class Solution {
    public boolean rotateString(String s, String goal) {
        char ch[] = s.toCharArray();
        int n = s.length();
        int count = 0;
        while(count<n){
            count++;
            String shift = "";
            int temp = ch[0];
            for(int i = 1 ; i<n ; i++){
                ch[i-1] = ch[i];
            }
            ch[n-1] = (char)(temp);
            for(int i = 0 ; i<n ; i++){
                shift+=ch[i];
            }
            if(shift.equals(goal)==true)
            return true;

        }
        return false;

    }
}