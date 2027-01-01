class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int left = 0;
        long maxSum = 0;
        long sum = 0 ; // this mf when i wrote int it got my two submission wrong 
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int r = 0; r < nums.length ; r ++ ){
            map.put(nums[r], map.getOrDefault(nums[r],0)+1);
            sum += nums[r];

            while (r - left + 1 > k){
                map.put(nums[left] , map.get(nums[left])-1);
                if (map.get(nums[left]) == 0){
                    map.remove(nums[left]);
                }
                sum-=nums[left];
                left++;
                
            }

            if (r - left + 1 == k){

            if (map.size() == k){
                maxSum = Math.max(maxSum, sum);
            }

            }
        
        }

        return maxSum;
        
    }
}
