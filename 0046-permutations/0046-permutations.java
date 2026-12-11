class Solution {
    public static void solve(List<List<Integer>> ans,List<Integer> output,int[] nums){
        if(output.size()==nums.length){
            ans.add(new ArrayList<>(output));
            return;}

            for(int i=0;i<nums.length;i++){
                if(output.contains(nums[i])){
                    continue;
                }
                output.add(nums[i]);
                solve(ans,output,nums);

                output.remove(output.size()-1);
            }

        
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> output=new ArrayList<>();
        solve(ans,output,nums);
        return ans;

    }
}