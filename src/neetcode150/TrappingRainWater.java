package neetcode150;

public class TrappingRainWater {
    public static void main(String[] args) {
        int[] heights = {3,0,1,2,5};
        System.out.println(collectRainWaterNaive(heights));
        System.out.println(collectRainWater(heights));
    }
    static int collectRainWater(int[] heights){
        int n = heights.length, water = 0;
        int[] leftMax = new int[heights.length], rightMax = new int[heights.length];
        leftMax[0] = heights[0];
        rightMax[n-1] = heights[n-1];
        for(int i = 1; i < n; i++){
            leftMax[i] = Math.max(leftMax[i-1],heights[i]);
            rightMax[n-i-1] = Math.max(rightMax[n-i],heights[n-i-1]);
        }
        for(int i = 1; i < n-1; i++){
            water += Math.min(leftMax[i],rightMax[i]) - heights[i];
        }
        return water;
    }
    static int collectRainWaterNaive(int[] heights){
        int n = heights.length, res = 0;
        for(int i = 1; i < n-1; i++){
            int leftMax = heights[i];
            for(int j = 0; j < i; j++){
                leftMax = Math.max(leftMax,heights[j]);
            }
            int rightMax = heights[i];
            for(int j = i + 1; j < n; j++){
                rightMax = Math.max(rightMax,heights[j]);
            }
            res += Math.min(leftMax,rightMax) - heights[i];
        }
        return res;
    }
}
