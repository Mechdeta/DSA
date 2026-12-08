class Solution {
    public void recurr(int i,int tar,int[] can,List<List<Integer>> ans,List<Integer> curr){
        if(tar==0){
            ans.add(new ArrayList<>(curr));
            return;
        }
        if(i==can.length)return;

        if(tar>=can[i]){
            curr.add(can[i]);
            recurr(i,tar-can[i],can,ans,curr);
            curr.remove(curr.size() -1);
        }
        recurr(i+1,tar,can,ans,curr);

    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> curr=new ArrayList<>();
        recurr(0,target,candidates,ans,curr);

        return ans;
    }
}