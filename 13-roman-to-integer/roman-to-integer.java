class Solution {
     public int romanValues(char ch){
        if (ch=='I') {
            return 1;
        }
        else if (ch=='V') {
            return 5;
        }
        else if (ch=='X') {
            return 10;
        }
        else if (ch=='L') {
            return 50;
        }
        else if (ch=='C') {
            return 100;
        }
        else if (ch=='D') {
            return 500;
        }
        else if (ch=='M') {
            return 1000;
        }
        return 0;
    }
    public int romanToInt(String st) {
        char ch[] = st.toCharArray();
        int n = ch.length;
        int i = 0;
        int ans = 0;
        while (i<n-1) {
            int current = romanValues(ch[i]);
            int next = romanValues(ch[i+1]);
            if (current<next) {
               ans+=next-current;
               i+=2; 
            }
            else{
                ans+=current;
                i++;
            }
        }
        if(i<n){
            ans+=romanValues(ch[n-1]);
        }
       

        return ans;
        
    }
}