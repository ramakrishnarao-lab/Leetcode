import java.util.Arrays;

public class ProductOfArrayExceptSelf238 {
    public static void main(String[] args) {

        int[] nums = {-1,1,0,-3,3};
        ProductOfArrayExceptSelf238 productOfArrayExceptSelf238 = new ProductOfArrayExceptSelf238();
        Arrays.stream(productOfArrayExceptSelf238.productExceptSelf(nums)).forEach(System.out::println);
    }

    private int[] productExceptSelf(int[] nums) {
        int[] product = new int[nums.length];
        int maxProduct = 1;
        int zeroCount = 0;
        if(nums.length > 1) {
            for(int i = 0; i <= nums.length - 1; i++) {
                if(nums[i]!=0){
                    maxProduct = maxProduct * nums[i];
                } else {
                    zeroCount++;
                    if(zeroCount>1) {
                        return product;
                    }

                }
            }
            for(int i=0; i<= nums.length-1; i++) {
                if(zeroCount==1 && nums[i]==0) {
                    product[i] = maxProduct;
                } else if(zeroCount==1) {
                    product[i] = 0;
                } else {
                    product[i] = maxProduct / nums[i];
                }
            }
        }
        return product;
    }
}
