class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> outer=new ArrayList<>();
        int i=0;
        while(i<nums.length-3){
            if(i>0 && nums[i]==nums[i-1]){
                i++;
                continue;
            }
            int j=i+1;
            while(j<nums.length-2){
                if(j>i+1 && nums[j]==nums[j-1]){
                    j++;
                    continue;
                }
                int k=j+1;
                int l=nums.length-1;
                while(k<l){
                    List<Integer> inner=new  ArrayList<>();
                    long sum=(long)nums[i]+nums[j]+nums[k]+nums[l];
                    if(sum==target){
                        inner.add(nums[i]);
                        inner.add(nums[j]);
                        inner.add(nums[k]);
                        inner.add(nums[l]);
                        outer.add(inner);
                        k++;
                        l--;
                        while(k<l && nums[k]==nums[k-1]){
                            k++;
                        }
                        while(k<l && nums[l]==nums[l+1]){
                            l--;
                        }
                    }else if(sum<target){
                        k++;
                    }else{
                        l--;
                    }
                }
                j++;
            }
            i++;
        }
        return outer;
    }
}