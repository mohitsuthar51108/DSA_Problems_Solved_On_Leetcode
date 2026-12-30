class Solution {
    public String sortVowels(String s) {
       char ch[] = s.toCharArray();
        int lower[] = new int[26];
        int upper[] = new int[26];
        for (int i = 0; i < ch.length; i++) {
             if (ch[i]=='a'||ch[i]=='i'||ch[i]=='e'||ch[i]=='o'||ch[i] =='u')   { 
                int x = ch[i]-'a';
                lower[x]++;
                ch[i] = '#';
             }
             if (ch[i]=='A'||ch[i]=='I'||ch[i]=='E'||ch[i]=='O'||ch[i] =='U') {   
                int x = ch[i]-'A';
                upper[x]++;
                ch[i] = '#';
             }
        }
        String sortedVowels = "";
        for (int i = 0; i < upper.length; i++) {
            while (upper[i]>0) {
                char c = (char)(i + 'A');
                sortedVowels+=c;
                upper[i]--;
            }
        }
        for (int i = 0; i < lower.length; i++) {
            while (lower[i]>0) {
                 char c = (char)(i + 'a');
                sortedVowels+=c;
                lower[i]--;
            }
        }
        int i = 0 , j = 0;
        while (j<sortedVowels.length()) {
            if (ch[i]=='#') {
                ch[i] = sortedVowels.charAt(j);
                j++;
            }
            i++;
        }
        String ans = "";
        for (int j2 = 0; j2 <ch.length; j2++) {
            ans+=ch[j2];
        }
        return ans;
    }
}