package day5;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.logging.Logger;


public class DemoLOgs {
    public static void main(String[] args) throws InterruptedException {
        try (Scanner scanner = new Scanner(System.in)) {
            Logger logger = Logger.getLogger(DemoLOgs.class.getName());
            //logger.setLevel(DEBUG);
            String[] recruiters={"Google","DLithe","Cognizant","accenture","zoho"};
            int day=0;
            try{
                 System.out.println("Enter the day to get name of the compamny");
            day=scanner.nextInt();day--;
            logger.info("Requested day"+day);
            Thread.sleep(2000);
            System.out.println(recruiters[day]);
            }catch(ArrayIndexOutOfBoundsException | InputMismatchException ae){
                if(ae.getClass().equals("InputMismatchException")){
                try (Scanner tc = new Scanner(System.in)) {
                    System.out.println("day must be between 1 and "+recruiters.length);
                    logger.severe(ae.toString());
                    day=tc.nextInt();
                }
                day--;
                logger.info("Requested day"+day);
                System.out.println(recruiters[day]);
                }else{ 
                System.out.println("day must be between 1 and "+recruiters.length);
                logger.severe(ae.toString());
                day=scanner.nextInt();day--;
                Thread.sleep(2000);
                logger.info("Requested day"+day);
                System.out.println(recruiters[day]);
                }

            }catch(Exception e){

            }
        }
   
    /*KYC kyc=KYC.getKyc();
    kyc.name="janvi";kyc.contact=78945612L; */
        
    }
    
    
}

class KYC {

    String name;long contact;
    private static KYC kyc = new KYC();
    public static KYC getKyc() {
        return kyc;
    }
    private KYC() {
    }
    
}
