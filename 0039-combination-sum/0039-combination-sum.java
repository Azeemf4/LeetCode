class Solution {
    public static void solve(List<List<Integer>> ans,List<Integer> output,int index,int target,int[] candidates){
        if(index==candidates.length){
            if(target==0){
                ans.add(new ArrayList<>(output));
            }return ;
        }
        if(candidates[index]<=target){
            output.add(candidates[index]);
            solve(ans,output,index,target-candidates[index],candidates);
        output.remove(output.size()-1);
        }

        solve(ans,output,index+1,target,candidates);

    }


    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> output=new ArrayList<>();
        int index=0;
        solve(ans,output,index,target,candidates);
        return ans;
    }
}