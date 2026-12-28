class Solution {
    public int trap(int[] arr) {
        int n = arr.length;
        int leftMax = 0 , rightMax = 0 , ans = 0;
        int maxIndex = -1 , maxHeight = Integer.MIN_VALUE;
        for(int i = 0 ; i<n ; i++){
             if(arr[i]>maxHeight){
                maxHeight = arr[i];
                maxIndex = i;
             }
        }
        for(int i = 0 ; i<maxIndex ; i++){
            if(leftMax>=arr[i]){
                ans+=leftMax-arr[i];
            }
            else{
                leftMax = arr[i];
            }
        }
        for(int i = n-1 ; i>maxIndex ; i--){
            if(rightMax>=arr[i]){
                ans+=rightMax-arr[i];
            }
            else{
                rightMax = arr[i];
            }
        }
        return ans;
    }
}