package day4;

public class minarray {
    
    public static void main(String[] args) {
        int[] nums={3,4,5,1,2};
        int l=0,r=nums.length-1;
        while(l<r){
            int m=l+(r-l)/2;
             if(nums[m]>nums[r]) l=m+1;
             else r=m;
        }
        System.out.println(nums[l]);
    }
    
}
