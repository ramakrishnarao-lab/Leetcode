public class RotateArray189 {

    public static void main(String[] args) {

        int[] nums = {-1,-100,3,99};
        int k = 3;
        if(k!= nums.length && nums.length>1) {
            if(k>nums.length) {
                k=k-nums.length;
            }
            for(int i=0; k+i<nums.length && nums.length-k+i<nums.length; i++) {
                int temp = 0;
                temp = nums[i];
                nums[i]=nums[nums.length-k+i];
                nums[nums.length-k+i] = nums[k+i];
                nums[k+i]=temp;

            }
        }


        for(int i=0; i< nums.length; i++) {
            System.out.print(nums[i]+",");
        }
    }
}
