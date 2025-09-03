public class FirstMissingPositive41 {

    public static void main(String args[]) {
        int nums[] = {3,4,-1,1};
        System.out.println(firstMissingPositiveCrct(nums));
    }

    public static int firstMissingPositive(int[] nums) {
        int firstMissingPositive = 0;
            for(int curIndex=0; curIndex<nums.length;curIndex++) {
                int temp;
                temp=nums[curIndex];
                while(temp>0 && temp<=nums.length && nums[nums[curIndex] - 1] != nums[curIndex]) {
                    nums[curIndex] = nums[nums[curIndex]-1];
                    nums[temp-1]=temp;
                }

            }
        int curIndex=0;
        while(curIndex<nums.length) {
            if(nums[curIndex]!=curIndex+1) {
                firstMissingPositive = curIndex+1;
                break;
            }
            curIndex++;
        }
        return firstMissingPositive;
    }


        public static int firstMissingPositiveCrct(int[] nums) {
            int n = nums.length;

            for (int i = 0; i < n; i++) {
                // Swap numbers to their correct positions
                while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                    int temp = nums[nums[i] - 1];
                    nums[nums[i] - 1] = nums[i];
                    nums[i] = temp;
                }
            }

            // Determine the first missing positive number
            for (int i = 0; i < n; i++) {
                if (nums[i] != i + 1) {
                    return i + 1;
                }
            }

            return n + 1; // If all numbers 1 to n are present, return n+1
        }
}
