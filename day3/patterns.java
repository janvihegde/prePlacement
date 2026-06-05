public class patterns {
    public static void floyds(String name) {
        int size=name.length();
        //right triangle
        for(int row=0;row<size;row++){
            for(int space=size-row-1;space>=0;space--){
                System.out.print(" ");
            }
            for(int col=0;col<=row;col++){
                System.out.print(name.charAt(col));
            }
            System.out.println();
        }
        //left triangle
         for(int row=0;row<size;row++){
            for(int col=0;col<=row;col++){
                System.out.print(name.charAt(col));
            }
            System.out.println();
        }
    }
    public static void sandclock(String name) {
        int size=name.length();
    //upper
    for(int row=size;row>=1;row--){
            for(int space=1;space<size-row;space++){
                System.out.print(" ");
            }
            for(int col=1;col<row*2-1;col++){
                System.out.print(name.charAt(col));
            }
            System.out.println();
        }
            
    //lower
      /* for(int row=0;row<size-1;row++){
            for(int space=size-1;space>row;space--){
                System.out.print(" ");
            }
            for(int col=0;col<row*2-1;col++){
                System.out.print(name.charAt(col));
            }
            System.out.println();*/
            
        }
       
    
    public static void main(String[] args) {
       //floyds("floyds");
        sandclock("janvi");
    }
}
