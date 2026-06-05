 

public class maxSubAarray {
    public static int subsum(int[] nums) {
        if(nums.length==1)
            return nums[0];
        else if(nums.length<=1)
            return -1;
        else{
            int cSum = nums[0];
            int mSum=nums[0];

            for(int i=1;i<nums.length;i++){
                cSum=Math.max(nums[i],cSum+nums[i]);
                mSum=Math.max(mSum,cSum);
            }
            return mSum;
            }

        }
    
    public static void main(String[] args) {
        System.out.println(subsum(new int[] {-2,1,-3,4,-1,2,1,-5,4}));
    }
}
