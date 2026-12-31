class Solution {
    public int[][] sortTheStudents(int[][] score, int k) {
        TreeMap<Integer,Integer> tm=new TreeMap<>(Collections.reverseOrder());
        int m=score.length;
        int n=score[0].length;
        for(int i=0;i<m;i++){
            tm.put(score[i][k],i);
        }
        int[][] res=new int[m][n];
        int i=0;
        for(int x:tm.keySet()){
            for(int j=0;j<n;j++){
                res[i][j]=score[tm.get(x)][j];
            }
            i++;
        }
        return res;
    }
}