public class TrappingRainWater {

    public static void main(String[] args) {
        int[] height = {4,2,0,3,2,5};
        TrappingRainWater trappingRainWater = new TrappingRainWater();
        System.out.println(trappingRainWater.trap(height));
    }

    public int trap(int[] height) {

        int i=0, j=height.length-1;
        int leftMax = height[i], rightMax = height[j], sum = 0;
        while(i<j){
            if (leftMax <= rightMax) {
                i++;
                leftMax = Math.max(leftMax, height[i]);
                sum = sum + leftMax - height[i];
            } else {
                j--;
                rightMax = Math.max(rightMax, height[j]);
                sum = sum + rightMax - height[j];
            }
        }

        return sum;
    }
}
