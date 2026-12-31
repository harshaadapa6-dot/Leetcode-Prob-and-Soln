class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<n;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }
        List<List<Integer>> res=new ArrayList<>();
        while(!hm.isEmpty()){
            List<Integer> l=new ArrayList<>();
            for(int i:hm.keySet()){
                if(hm.get(i)>0){
                    l.add(i);
                    hm.put(i,hm.get(i)-1);
                }
            }
            hm.values().removeIf(v -> v == 0);
            res.add(l);
        }
        return res;
    }
}