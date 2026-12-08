class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int total=0;
        for(int i=0;i<n;i++){
            total= total+nums[i];           
        }
        int lefts=0;
        for(int i=0;i<n;i++){
            int rights=total-lefts-nums[i];
        
        if(lefts==rights){
            return i;
        }
        
        lefts+=nums[i];
        
    }
                 return -1;
         }

}