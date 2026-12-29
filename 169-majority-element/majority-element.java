class Solution {
    public int majorityElement(int[] arr) {
        int n = arr.length;
        int candidate = 0 , count = 0;
        for (int i = 0; i < n; i++) {
            if (count==0) {
                candidate = arr[i];
                count = 1;
            }
            else{
                if (candidate==arr[i]) {
                    count++;
                }
                else{
                    count--;
                }
            }
        }
        int Majority = candidate;
        count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (Majority==arr[i]) {
                count++;
            }
        }
         return Majority;
    }
}