class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        
        for(int num : nums){
            set.add(num);
        }

        int maxLen = 0;

        for(int num : set){
            if(set.contains(num-1)){
                continue;
            }
            else{
                int currLen = 0;
                int temp = num;

                while(set.contains(temp)){
                    currLen++;
                    temp++;
                }

                maxLen = Math.max(maxLen, currLen);
            }
        }

        return maxLen;
    }
}