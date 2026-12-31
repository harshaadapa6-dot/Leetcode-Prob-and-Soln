class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int[] i:edges){
            for(int j:i){
                hm.put(j,hm.getOrDefault(j,0)+1);
            }
        }
        int res=0,freq=0;
        for(int m:hm.keySet()){
            if(hm.get(m)>freq){
                freq=hm.get(m);
                res=m;
            }
        }
        return res;
    }
}