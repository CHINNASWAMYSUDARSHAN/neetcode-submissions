class Solution {
    public int removeDuplicates(int[] nums) {
        int remove=0;
        for(int i=0;i<nums.length;i++){
            if(nums[remove]!=nums[i]){
                 remove++;
                nums[remove]=nums[i];
               
            }
        }    
        return remove+1;    
    }
}