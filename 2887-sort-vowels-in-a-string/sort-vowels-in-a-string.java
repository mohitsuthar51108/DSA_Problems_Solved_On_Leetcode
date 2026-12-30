class Solution {
    public String sortVowels(String s) {
        char ch[] = s.toCharArray();
        ArrayList<Integer>sequence = new ArrayList<>();
        for (int i = 0; i < ch.length; i++) {
             if (ch[i]=='a'||ch[i]=='i'||ch[i]=='e'||ch[i]=='o'||ch[i] =='u')   { 
                int x = ch[i]    ;
                sequence.add(x);  
                ch[i] = '#';
             }
             if (ch[i]=='A'||ch[i]=='I'||ch[i]=='E'||ch[i]=='O'||ch[i] =='U') {   
                int x = ch[i]    ;
                sequence.add(x) ; 
                ch[i] = '#';
             }
        }
        sequence.sort(null);
        int i1 = 0 , j = 0;
        while (j<sequence.size()) {
            if (ch[i1]=='#') {
                int temp = sequence.get(j);
                char c = (char)(temp);
                ch[i1] = c;
                j++;
            }
            i1++;
        }
        String ans = "";
        for (int i = 0; i < ch.length; i++) {
            ans+=ch[i];
        }
        return ans;
    }
}