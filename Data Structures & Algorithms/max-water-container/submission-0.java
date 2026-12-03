class Solution {
    public int maxArea(int[] heights) {
        int max=0;
        int low=0,high=heights.length-1;
        while(low<high){
            int indexDiff=high-low;
            int min=heights[low]<heights[high]?heights[low]:heights[high];
            int water=indexDiff*min;
            if(water>max){
                max=water;
            }
            if(heights[low]<=heights[high]){
                low++;
            }else{
                high--;
            }
            
        }
        return max;
    }
}
