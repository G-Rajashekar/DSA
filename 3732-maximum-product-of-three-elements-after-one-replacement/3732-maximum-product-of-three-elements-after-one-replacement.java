class Solution {
    public long maxProduct(int[] nums) {
        
        int n=nums.length;
        long m1=0,m2=0;

        for (int i=0;i<n;i++){
            long num=Math.abs((long)nums[i]);

            if (num>m1){
                m2=m1;
                m1=num;
            }
            else if (num>m2){
                m2=num;
            }
        }
        return m1*m2*100000L;
    }
}