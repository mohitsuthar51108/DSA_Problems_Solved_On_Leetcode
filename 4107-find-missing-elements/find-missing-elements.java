class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int max = Integer.MIN_VALUE , min = Integer.MAX_VALUE;
        int n = nums.length;
        for(int i = 0 ; i<n ; i++){
            if(nums[i]>max){
                max = nums[i];
            }
            if(nums[i]<min){
                min = nums[i];
            }
        }
        int expectedLength = (max-min) + 1;
        List<Integer>ans = new ArrayList<>();
        int x = expectedLength - n;
        int value = min;
        Map<Integer, Boolean> m = new HashMap<>();
        for(int i = 0 ; i<n ; i++){
            m.put(nums[i] , true);
        }
       int i = 0;
       while(i<x){
        value+=1;
        if(m.get(value)==null){
            ans.add(value);
            i++;
        }
       }
        return ans;
    }
}