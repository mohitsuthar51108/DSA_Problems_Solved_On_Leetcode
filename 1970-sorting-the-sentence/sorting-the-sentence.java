class Solution {
    public String sortSentence(String s) {
        char ch[] = s.toCharArray();
        int arr[][] = new int[10][1];
        for (int i = 0; i < ch.length; i++) {
            boolean check = Character.isDigit(ch[i]);
            if (check) {
                int x = ch[i] - '0';
                arr[x][0] = i;
            }
        }

        ArrayList<String>ans = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
             int index = arr[i][0];
             String s1 = "";
             int index1 = index;
             while (ch[index1]!=' '&&index1>0) {
                index1--;
             }
             int x = index1;
             for (int j = x; j <index; j++) {
                s1+=ch[j];
             }
             ans.add(s1);

        }


        String finalans = "";
        for (int i = 0; i < ans.size(); i++) {
            String st= ans.get(i);
            if (st==" ") {
                ans.remove(st);
            }
        }
        for (int i = 0; i < ans.size(); i++) {
            String st = ans.get(i);
            finalans+=st;
            finalans+=" ";
        }
        finalans = finalans.stripLeading();
        finalans = finalans.stripTrailing();
        finalans = finalans.replaceAll("  " , " ");
        return finalans;
    }
}