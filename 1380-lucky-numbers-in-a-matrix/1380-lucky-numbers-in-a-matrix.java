class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[] r=new int[m];
        int[] c=new int[n];
        int x=0;
        int y=0;
        for(int i=0;i<m;i++){
            int min=matrix[i][0];
            for(int j=0;j<n;j++){
                min=Math.min(min,matrix[i][j]);
            }
            r[i]=min;
        }
        for(int i=0;i<n;i++){
            int max=matrix[0][i];
            for(int j=0;j<m;j++){
                max=Math.max(max,matrix[j][i]);
            }
            c[i]=max;
        }
        List<Integer> res=new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(r[i]==c[j]){
                    res.add(r[i]);
                }
            }
        }
        return res;

    }
}