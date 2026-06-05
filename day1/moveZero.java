import java.util.Arrays;

public class moveZero{
    public static void move(int[] trucks) {
        int v=0,t=0,size=trucks.length;
while(t<size){
    if(trucks[t]!=0){
        trucks[v]=trucks[t];
        v++;
    }
    t++;
}
Arrays.fill(trucks,v,size,0);
System.out.println(Arrays.toString(trucks));
    }
    public static void main(String[] args) {
        move(new int[] {20,0,19,5,0,3,10,0,2});
    }
}