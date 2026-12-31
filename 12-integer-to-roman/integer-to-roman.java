class Solution {
    public  String integerToRoman(int x){
        if (x==1) {
            return "I";
        }
        else if (x==5) {
            return "V";
        }
        else if (x==10) {
            return "X";
        }
        else if (x==50) {
            return "L";
        }
        else if (x==100) {
            return "C";
        }
        else if (x==500) {
            return "D";
        }
        else if (x==1000) {
            return "M";
        }
        else if (x==4) {
            return "IV";
        }
        else if (x==9) {
            return "IX";
        }
        else if (x==40) {
            return "XL";
        }
        else if (x==90) {
            return "XC";
        }
        else if (x==400) {
            return "CD";
        }
        else if (x==900) {
            return "CM";
        }
        return "";
    }
    public String intToRoman(int num) {
       int ans= 0 , r = 0;
        int times = 1;
        ArrayList<String>result = new ArrayList<>();
        while (num>0) {
            r = num%10;
            num/=10;
            ans = r*times;
            times*=10;
            if (ans>1&&ans!=4&&ans<5) {
                for (int i = 1; i <=ans; i++) {
                    String temp = integerToRoman(1);
                    result.add(temp);
                }
            }
            else if (ans>5&&ans<10&&ans!=9) {
                int x = ans-5;
                for (int i = 1; i <=x; i++) {
                    String temp = integerToRoman(1);
                    result.add(temp);
                }
                result.add(integerToRoman(5));
            }
            else if (ans==4||ans==9||ans==40||ans==90||ans==400||ans==900) {
                String temp = integerToRoman(ans);
                 result.add(temp) ;
            } 
            else if (ans/10>1&&ans>10&&ans<50&&ans!=40) {
                int x = ans/10;
                for (int i = 1; i <=x; i++) {
                    String temp = integerToRoman(10);
                    result.add(temp);
                }
            }
            else if (ans/10>1&&ans>50&&ans<100&&ans!=90) {
                int x1 = ans-50;
                int x = x1/10;
                for (int i = 1; i <=x; i++) {
                    String temp = integerToRoman(10);
                    result.add(temp);
                }
                result.add(integerToRoman(50));
            }
            else if (ans/100>1&&ans>100&&ans<500&&ans!=400) {
                int x = ans/100;
                for (int i = 1; i <=x; i++) {
                    String temp = integerToRoman(100);
                    result.add(temp);
                }
            }
            else if (ans/100>1&&ans>500&&ans<1000&&ans!=900) {
                int x1 = ans-500;
                int x = x1/100;
                for (int i = 1; i <=x; i++) {
                    String temp = integerToRoman(100);
                    result.add(temp);
                }
                result.add(integerToRoman(500));
            }
            else if (ans/1000>1&&ans>1000) {
                int k = ans/1000;
                for (int i = 1; i <=k; i++) {
                    String temp = integerToRoman(1000);
                    result.add(temp);
                }
            }
            else{
                result.add(integerToRoman(ans));
            }
        }
        String finalans = "";
        for (int i = result.size()-1; i>=0; i--) {
           String temp = result.get(i);
           finalans+=temp;
        } 
        return finalans;
    }
}