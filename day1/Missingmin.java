import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Missingmin {


    public static void main(String[] args) {
         List<Integer> invoice = Arrays.asList(8,10,3,1,4,2,5);
    int mini = Collections.min(invoice);
    
    while(true){
        int curr=mini+1;
        if(invoice.contains(curr))
            mini=curr;
        else{
        System.out.println("Missing min is "+curr); 
        return;
        }
        
    }
      

    }
}
