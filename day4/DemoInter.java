package day4;


//remote
interface FeedRemote{
    //row batch ,col feedback
    String[][] feedbacks=new String[2][3];
    void createFeedback(int id,String comment);
    void  readFeedback(int id);
    void deleteFeedback(int id);
}
//service
class FeedbackService implements FeedRemote{

 
    @Override
    public void createFeedback(int id, String comment) {
        if(id>=0&&id<feedbacks.length){
            for(int index=0;index<3;index++){
                if(feedbacks[id][index]==null||feedbacks[id][index]==""){
                    feedbacks[id][index]=comment;
                    System.out.println(comment+"noted");
                    return;

                }
                }
                System.out.println("Feedback buffer ful;");
            }else System.out.println("invalid");
        }
    

    @Override
    public void readFeedback(int id) {
        if(id>=0&&id<feedbacks.length){


        }
    }

    @Override
    public void deleteFeedback(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteFeedback'");
    }

}

public class DemoInter {
    public static void main(String[] args) {
        FeedbackService ser = new FeedbackService();
        ser.createFeedback( 1, "Good");
        ser.createFeedback(0,"bad");
        

    }
    
}
