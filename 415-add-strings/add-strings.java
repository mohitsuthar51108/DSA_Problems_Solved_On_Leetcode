class Solution {
    public String addStrings(String s1, String s2) {
        char ch1[] = s1.toCharArray();
        char ch2[] = s2.toCharArray();
        int l1 = ch1.length , l2 = ch2.length;
        int start = 0 , end = l1-1;
        while (start<end) {
            int num1 = ch1[start] , num2 = ch1[end];
            num1 = num1 + num2;
            num2 = num1 - num2;
            num1 = num1 - num2;
            ch1[start] = (char)(num1);
            ch1[end] = (char)(num2);
            start++;
            end--;
        }
        start = 0 ;
        end = l2-1;
            while (start<end) {
            int num1 = ch2[start] , num2 = ch2[end];
            num1 = num1 + num2;
            num2 = num1 - num2;
            num1 = num1 - num2;
            ch2[start] = (char)(num1);
            ch2[end] = (char)(num2);
            start++;
            end--;
        }
        int i = 0 , j = 0;
        int carry = 0 , sum = 0;
        ArrayList<Character>result = new ArrayList<>();
        while (i<l1&&j<l2) {
            int t1 = ch1[i]-'0';
            int t2 = ch2[j]-'0';
            sum = t1 + t2+carry;
            carry = sum/10;
            sum = sum%10;
            sum+='0';
            char c = (char)(sum);
            result.add(c);
            i++;
            j++;
        }
        while (i<l1) {
            sum = ch1[i]-'0';
            sum+=carry;
            carry = sum/10;
            sum%=10;
            sum+='0';
            char c = (char)(sum);
            result.add(c);
            i++; 
        }
        while (j<l2) {
            sum = ch2[j]-'0';
            sum+=carry;
            carry = sum/10;
            sum%=10;
            sum+='0';
            char c = (char)(sum);
            result.add(c);
            j++;
        }
        String ans  = "";
        while (carry>0) {
            int x = carry + '0';
            char c = (char)(x);
            ans+=c;
            carry-='0';
            carry/=10;
        }
        for (int k = result.size()-1; k >=0; k--) {
            char temp = result.get(k);
            ans+=temp;
        }
        return ans;
    }
}