public class MoveZeroes {

    public static void main(String[] args) {
        int[] nums={45192,0,-659,-52359,-99225,-75991,0,-15155,27382,59818,0,-30645,-17025,81209,887,64648};
        moveZeroes(nums);
    }

    /*private static void moveZeroes(int[] nums) {
        int nextZeroPlace = nums.length-1;
        int tmp;
        MoveZeroes moveZeroes = new MoveZeroes();
        for(int i=0, j=1; i<nums.length&&i<nextZeroPlace; i++){
                if(nums[i]==0 && nextZeroPlace>=0){
                    tmp=nums[nextZeroPlace];
                    nums[nextZeroPlace]=0;
                    nums[i]=tmp;
                    nextZeroPlace--;
                }
        }

        for(int i=0; i<=nextZeroPlace; i++) {
            for (int j=i+1; j<=nextZeroPlace;j++) {
                if(nums[i]>nums[j]) {
                    tmp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = tmp;
                }
            }
        }

        for (int a:nums){
            System.out.println(a);
        }

    }
    public int[] swap(int[] nums, int anchor, int mover){
        return nums;
    }*/
    /*private static void moveZeroes(int[] nums) {
        for (int i=0; i<nums.length-1; i++) {
                for (int j=1; (i+j)<nums.length && nums[i]==0;) {
                    if(nums[i]==0){
                        nums[i]=nums[i+j];
                        nums[i+j]=0;
                    } else {
                        j++;
                    }

                }
        }
        for (int a:nums){
            System.out.println(a);
        }
    }*/

    private static void moveZeroes(int[] nums) {
        int insertPos = 0;
        for(int i=0; i< nums.length; i++) {
            if (nums[i]!=0) {
                nums[insertPos]=nums[i];
                insertPos++;
            }
        }

        while (insertPos<nums.length){
            nums[insertPos]=0;
            insertPos++;
        }

        for (int a:nums){
            System.out.println(a);
        }
    }

}
