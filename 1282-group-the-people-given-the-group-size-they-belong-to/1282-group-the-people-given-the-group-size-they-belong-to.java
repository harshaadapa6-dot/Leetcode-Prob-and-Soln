class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        HashMap<Integer,List<Integer>> hm=new HashMap<>();
        for(int i=0;i<groupSizes.length;i++){
            if(!hm.containsKey(groupSizes[i])){
                hm.put(groupSizes[i],new ArrayList<>());
            }
            hm.get(groupSizes[i]).add(i);
        }
        List<List<Integer>> res=new ArrayList<>();
        for(int k:hm.keySet()){
            List<Integer> l=hm.get(k);
            int n=0;
            while(n<l.size()){
                List<Integer> ll=new ArrayList<>();
                for(int i=n;i<n+k && i<l.size();i++){
                    ll.add(l.get(i));
                }
                res.add(ll);
                n+=k;
            }
        }
        return res;
    }
}