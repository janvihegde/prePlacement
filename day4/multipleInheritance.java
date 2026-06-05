package day4;

import java.util.Arrays;

class Store{
    String[] feedbacks={};
    public void viewAllFeedbacks(){
        System.out.println(Arrays.toString(feedbacks));
    }
}
class JavaBatch extends Store{
    String expertName="";
    public JavaBatch(int size){
        feedbacks = new String[size];
    }
    public void addFeedback(String comments){
        for(int i=0;i<feedbacks.length;i++){
            if(feedbacks[i]==null||feedbacks[i]==""){
                feedbacks[i]=comments;
                System.out.println("feedback noted");return;
            }
        }System.out.println("Buffer is full cant add your feedback");
    }
    

}
class SoftSkill extends Store{
    public SoftSkill(){
        feedbacks =new String[]{"training i gd","learnt body language","need to pace"};
    }
    
    public void read(int i){
        if( i<0||i>=feedbacks.length)
            System.out.println("invalid feedback");
        else
            System.out.println(feedbacks[i]);   

}
}

public class multipleInheritance {
    public static void main(String[] args) {
        //factory patter
        Store str =new SoftSkill();
        str.viewAllFeedbacks();
        str=new JavaBatch(4);
        str.viewAllFeedbacks();

        /*JavaBatch jb =new JavaBatch(2);
        jb.expertName="asd";
        jb.addFeedback("expected foundations");
        jb.addFeedback("need help");;
        jb.addFeedback("array is diff");
        jb.viewAllFeedbacks(); 

        SoftSkill soft =new SoftSkill();
        soft.read(9);
        soft.viewAllFeedbacks();*/


    }
}
