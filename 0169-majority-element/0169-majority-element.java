class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<nums.length;i++){
           int x= nums[i];
           map.put(x,map.getOrDefault(x,0)+1);

           if(map.get(x)>nums.length/2){
            return x;
           }
        }
        return -1;
    }
}