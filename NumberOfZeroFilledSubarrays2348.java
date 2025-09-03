public class NumberOfZeroFilledSubarrays2348 {

    public static void main(String args[]) {
        int nums[] = {0, 0, 0, 2, 0, 0};
        System.out.println(zeroFilledSubarray(nums));
    }

    public static long zeroFilledSubarray(int[] nums) {
        long numOfZeroSubArray = 0;
        int curZeroLength = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                curZeroLength = curZeroLength + 1;
            } else if (curZeroLength > 0) {
                for (int j = 0; j < curZeroLength; j++) {
                    numOfZeroSubArray = numOfZeroSubArray + (curZeroLength - j);
                }
                curZeroLength = 0;
            }
        }
        if (curZeroLength > 0) {
            for (int j = 0; j < curZeroLength; j++) {
                numOfZeroSubArray = numOfZeroSubArray + (curZeroLength - j);
            }
            return numOfZeroSubArray;
        }
        return numOfZeroSubArray;
    }
    private static long getNumOfZeroSubArray ( int curZeroLength, long numOfZeroSubArray){
        for (int j = 0; j < curZeroLength; j++) {
            numOfZeroSubArray = numOfZeroSubArray + (curZeroLength - j);
        }
        return numOfZeroSubArray;
    }
}