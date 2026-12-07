// https://leetcode.com/problems/container-with-most-water/

//Brute Force
class ConstainerWithMostWater {
    public int maxArea(int[] height) {
        int result = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i+1; j < height.length; j++) {
                int width = j - i;
                int area = Math.min(height[i], height[j]) * width;
                if (area >= result) {
                    result = area;
                }
            }
        }
        return result;
    }
}