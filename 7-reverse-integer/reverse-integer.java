class Solution {
    public int reverse(int x) {
        
        int ans=0;
        while(x!=0){   
            int dig=x%10;
            int newa=ans*10+dig;
            if((newa-dig)/10!=ans){
                return 0;
            }         
            x=x/10;
            ans=newa;
        }
        //if(ans>Integer.MAX_VALUE||ans<Integer.MIN_VALUE)return 0;
        return ans;
    }
}