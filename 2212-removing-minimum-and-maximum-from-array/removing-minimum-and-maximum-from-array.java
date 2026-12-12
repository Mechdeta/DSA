class Solution {
    public int minimumDeletions(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int mini=0,maxi=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(min>nums[i]){
                min=nums[i];
                mini=i;
            }
            if(max<nums[i]){
                maxi=i;
                max=nums[i];
            }
        }
        int dist=Math.abs(maxi-mini);
        int ans1=maxi+1;
        int ans2=n-maxi;
        int ans3=mini+1;
        int ans4=n-mini;
        //int minimum=Math.min(Math.min(ans1,ans3),Math.min(ans2,ans4));
        int cas1=Math.max(ans1,ans3);
        int case2=Math.max(ans2,ans4);
        int cas3=Math.min(ans1+ans4,ans2+ans3);

        return Math.min(cas1,Math.min(cas3,case2));
    }
}