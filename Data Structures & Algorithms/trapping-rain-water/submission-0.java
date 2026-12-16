class Solution {
    public int trap(int[] height) {
        int total = 0, low = 0, high = height.length - 1;
        int leftMax = 0, rightMax = 0;
        while (low < high) {
            if (height[low] <= height[high]) {
                if (leftMax > height[low]) {
                    total += leftMax - height[low];
                } else {
                    leftMax = height[low];
                }
                low++;
            }else{
                if(rightMax>height[high]){
                    total+=rightMax-height[high];
                }else{
                    rightMax=height[high];
                }
                high--;
            }
        }
        return total;
    }
}
