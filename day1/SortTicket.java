import java.util.Arrays;

public class SortTicket{
    public static void sort(int[] tickets) {
            int l=0,t=0,r=tickets.length-1;
            while(t<=r){
                if(tickets[t]==0){
                    tickets[t]^=tickets[l];
                    tickets[l]^=tickets[t];
                    tickets[t]^=tickets[l];          
                    l++;t++;

                }
                else if(tickets[t]==1){
                    t++;
                }
                else{
                    tickets[t]^=tickets[r];
                    tickets[r]^=tickets[t];
                    tickets[t]^=tickets[r];
                    r--;
                }
            }
            System.out.println(Arrays.toString(tickets));

    }

    public static void main(String[] args) {
        sort(new int[] {2,0,0,1,0,2,0,1});
    }

}