class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> outer = new ArrayList<>();
        int i = 0;
        while (i < nums.length - 2) {
            int j = i + 1;
            int k = nums.length - 1;

            while (j < k) {
                List<Integer> inner = new ArrayList<>();
                // System.out.println(nums[i]+" "+nums[j]+" "+nums[k]);
                if (nums[i] + nums[j] + nums[k] == 0) {
                    inner.add(nums[i]);
                    inner.add(nums[j]);
                    inner.add(nums[k]);
                    Collections.sort(inner);
                    if (!outer.contains(inner) && inner.size() != 0) {
                        outer.add(inner);
                    }
                }
                if (nums[i] + nums[j] + nums[k] < 0) {
                    j++;
                } else {
                    k--;
                }
            }
            i++;
        }

        return outer;
    }
}
