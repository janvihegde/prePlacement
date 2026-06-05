
package day6;

import java.util.Arrays;

public class lis {
    public static int findLength(int[] arr){
        int size=arr.length,mLength=1;
        int[] dp=new int[size];
        Arrays.fill(dp,1);
        for(int i=0;i<size;i++){
            for(int comp=0;comp<i;comp++){
                if(arr[i]>arr[comp])
                    dp[i]=Math.max(dp[i],dp[comp]+1);

            }mLength=Math.max(mLength,dp[i]);
        }return mLength;
    }
    public static void main(String[] args) {
        int[] ip={0,1,0,3,2,8};
        System.out.println(findLength(ip));
        

    }
}