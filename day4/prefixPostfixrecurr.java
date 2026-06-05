package day4;

import java.util.Arrays;

public class prefixPostfixrecurr {
    public static void psum(int[] og,int[] pre,int index){
        if(index==0){
            pre[0]=og[0];
            return;
        }
        psum(og,pre,index-1);
        pre[index]=pre[index-1]+og[index];


    }
    public static void posum(int[] og,int[] post,int index){
        if(index==og.length-1){
            post[index]=og[index];
            return;
        }
        posum(og,post,index+1);
        post[index]=post[index+1]+og[index];


    }

    public static void main(String[] args) {
      int[]arr ={23,12,98,45,18,45,12,98};
      int[] sumPre=new int[arr.length];
      int[] sumPost=new int[arr.length];
      psum(arr,sumPre,arr.length-1);
      System.out.println("prefix sum");
      System.out.println(Arrays.toString(sumPre));
      posum(arr,sumPost,0);
      System.out.println("postfix sum");
      System.out.println(Arrays.toString(sumPost));
}
}
