class Solution {
  public void mksub(int i,int nums[], List<List<Integer>> result, List<Integer> curr ){
    if(i==nums.length){
        result.add(new ArrayList(curr));
        return ;
    }
      curr.add(nums[i]);
    mksub(i+1,nums,result,curr);
    curr.remove(curr.size()-1);
    mksub(i+1,nums,result,curr);


  }


    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result= new ArrayList<>();
        List<Integer> curr= new ArrayList<>();
       mksub(0,nums,result,curr);
       return result;
        
    }
}