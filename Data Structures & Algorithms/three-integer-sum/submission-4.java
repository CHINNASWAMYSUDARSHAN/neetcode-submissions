class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
           List<List<Integer>> outer=new ArrayList<>();
        Arrays.sort(nums);
        int i=0;
        while(i<nums.length-2){
            if(i>0 && nums[i]==nums[i-1]){
                i++;
                continue;
            }
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                List<Integer> inner=new ArrayList<>();
                if(nums[i]+nums[j]+nums[k]==0){
                    inner.add(nums[i]);
                    inner.add(nums[j]);
                    inner.add(nums[k]);
                     outer.add(inner);       
                     j++;
                     k--;
                     while(j<k && nums[j]==nums[j-1]){
                        j++;
                     }while(j<k && nums[k]==nums[k+1]){
                        k--;
                     }
                }else if(nums[i]+nums[j]+nums[k]<0){
                    j++;
                }else{
                    k--;
                }
            }
            i++;
        }
        return outer;
    }
}
