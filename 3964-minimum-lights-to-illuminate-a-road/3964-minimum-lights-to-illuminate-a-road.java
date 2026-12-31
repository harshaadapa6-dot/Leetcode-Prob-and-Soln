class Solution {
    public int minLights(int[] lights) {
        int res=0;
        int n=lights.length;
        int[] ran=new int[n+1];
        for(int i=0;i<n;i++){
            int v=lights[i];
            if(v==0) continue;
            int l=Math.max(0,i-v);
            int r=Math.min(n-1,i+v);
            ran[l]++;
            ran[r+1]--;
        }
        int re=0,a=0,count=0;
        for(int i=0;i<n;i++){
            a+=ran[i];
            if(a==0){
                count++;
                if(count==3){
                    re++;
                    count=0;
                }
            }else if(count>0){
                count=0;
                re++;
            }
        }
        if(count>0) re++;
        return re;
    }
}