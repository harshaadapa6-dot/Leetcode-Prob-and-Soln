class Solution {
    public boolean checkIfExist(int[] a) {
        boolean is=false;
        int n=a.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(a[i]==2*a[j]){
                    is=true;
                    break;
                }
            }
        }
        return is;
    }
}