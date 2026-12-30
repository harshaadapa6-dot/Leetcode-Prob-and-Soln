class Solution {
    
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<n;i++){
            int temp=target-nums[i];
            if(hm.containsKey(temp)){
                return new int[]{hm.get(temp),i};
            }
            hm.put(nums[i],i);
        }
        return new int[] {};
    }
}