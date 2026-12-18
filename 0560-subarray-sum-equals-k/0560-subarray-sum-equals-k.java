class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;

        //prefixSum -> freq
        map.put(0, 1);

        for(int i=0; i<nums.length; i++){
            prefixSum += nums[i];
            int rest = prefixSum - k;

            if(map.containsKey(rest)){
                count += map.get(rest);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        
        return count;
    }
}