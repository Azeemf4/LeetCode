
class Solution {
    public static void solve(List<List<Integer>> ans,List<Integer> output,int index,int nums[]){
        if(index>=nums.length){
            ans.add(new ArrayList<>(output));
            return ;

        }
        int cv=nums[index];
        output.add(cv);
    solve(ans,output,index+1,nums);

    output.remove(output.size()-1);
    while(index+1<nums.length && nums[index] ==nums[index +1]){
        index++;
    }

    solve(ans,output,index+1,nums);
    }



    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int index=0;
        solve(ans,output,index,nums);
        return ans;
    }
}