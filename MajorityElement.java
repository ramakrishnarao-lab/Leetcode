public class MajorityElement {

    public static void main(String[] args) {

        int[] nums = {2,2,1,1,1,2,2};
        System.out.println(majorityElement(nums));
    }

    private static int majorityElement(int[] nums) {
        int majorityNumber = 0, votes = 0;
        for (int i=0; i<nums.length; i++){
            if(votes==0) {
                votes++;
                majorityNumber=nums[i];
            } else if(majorityNumber==nums[i]){
                votes++;
            } else {
                votes--;

            }
        }
        return majorityNumber;
    }
}
