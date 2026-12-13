class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int i=0;
        int j=0;

        int k = -1;
        ArrayList<Integer> list = new ArrayList<>();
        while(i < nums1.length && j < nums2.length){
            if(nums1[i] == nums2[j]){
                if(list.isEmpty()){
                    list.add(nums1[i]);
                    k++;
                }
                else if(nums1[i] != list.get(k)){
                    list.add(nums1[i]);
                    k++;
                }
                i++;
                j++;
            }
            else if(nums1[i] < nums2[j]){
                i++;
            }
            else{
                j++;
            }
        }
        int[] ans = new int[list.size()];
        for(i=0; i<ans.length; i++){
            ans[i] = list.get(i);
        }

        return ans;

    }
}