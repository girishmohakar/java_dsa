class Solution {
    public long maxSum(List<Integer> nums, int m, int k) {
        int l = 0 ;
        long maxSum= 0 ;
        long sum = 0 ;

        HashMap<Integer,Integer> map = new HashMap<>();

        for (int r = 0 ; r < nums.size() ; r++  ){
            map.put(nums.get(r), map.getOrDefault(nums.get(r), 0)+1);
            sum = sum + nums.get(r);
            while (r - l + 1 > k){
                map.put(nums.get(l), map.get(nums.get(l))-1);

                if (map.get(nums.get(l))==0){
                    map.remove(nums.get(l));
                }
                sum = sum - nums.get(l);
                l++;
            }

            if (r - l + 1 == k){
                if (map.size() >= m){
                    maxSum = Math.max(maxSum,sum);
                }
            }
        }

        return maxSum; 
        
    }
}
