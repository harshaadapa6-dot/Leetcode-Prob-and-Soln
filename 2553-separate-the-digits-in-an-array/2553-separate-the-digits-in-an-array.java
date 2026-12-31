class Solution {
    public int[] separateDigits(int[] nums) {
        int n=nums.length;
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<n;i++){
            String s=Integer.toString(nums[i]);
            for(int j=0;j<s.length();j++){
                l.add(s.charAt(j)-'0');
            }
        }
        int[] a = new int[l.size()];
        for (int i = 0; i < l.size(); i++) {
            a[i] = l.get(i);
        }
        return a;
    }
}