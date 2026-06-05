package day2;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;

public class kyc {
    static  Map<String,String> patterns = new HashMap<>();
    static{
        patterns.put("name","^[A-Za-z ]{3,}$");
        patterns.put("pasword","^(?=.[@#$!_])[A0Za-z0-9=.@#$_!]{8,}$");
        patterns.put("aadhar","^[0-1]{12}$");
        patterns.put("pan","^[A-Z]{5}[0-9]{4}[A-Z]{1}$");
        patterns.put("email","[a-z0-9-_]{2,}@[a-z]\\.[a-z]{2,}$")

        ;

    }
    public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
   
    System.out.println("KYC");
    System.out.println("Name");
    String fullName = sc.nextLine();
    
    System.out.println("Password");
    String password = sc.next();

    System.out.println("Aadhar");
    Long aadhar = sc.nextLong();
    System.out.println("Pan number");
    String pan = sc.next();
    System.out.println("email");
    String email = sc.next();
    if(!Pattern.matches(patterns.get)("name"),fullName)
        System.out.println("invalid name");
    sc.close();
    }

}
