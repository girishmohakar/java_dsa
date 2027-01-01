class Solution {
    public int totalFruit(int[] fruits) {
        int left = 0 ;
        int maxW = 0 ;

        HashMap<Integer , Integer> map = new HashMap<>();

        for (int i = 0 ; i < fruits.length; i++){
            map.put(fruits[i],map.getOrDefault(fruits[i],0)+1);
            // frequency check karega each number ki

            while(map.size()>2){ //jabtak 2 se jyada type ke fruit hai tabtak
                map.put(fruits[left],map.get(fruits[left])-1);
                // last wale ki freq kam karte jao , until 2 hi type ke fruit he nahi bach jate // why 2 because we need to remove all the concurrency . 

                if (map.get(fruits[left]) == 0){ 
                    map.remove(fruits[left]);
                }
                left++;
            }
            maxW = Math.max(maxW , i - left + 1);
        }
        return maxW;
    }
}
