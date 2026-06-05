


public class stockbest{

    public static void main(String[] args) {
        int[] stocks ={7,1,4,5,3,6,4};
        if(stocks.length<2) return;
        int cb =stocks[0], cSell = stocks[1];
        int mp=cSell-cb;
        for(int curr=1;curr<stocks.length;curr++){
            int cp=stocks[curr]-cb;
            if(cp>mp){
            mp=cp;
            cSell=stocks[curr];
        }
        if(stocks[curr]<cb){
            cb=stocks[curr];
        }
        
    }
    System.out.println((cSell-mp)+" "+cSell);

    }

}