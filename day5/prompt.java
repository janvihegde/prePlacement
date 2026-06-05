package day5;

import java.io.IOException;
import java.util.Scanner;

public class prompt {
    public static void main(String[] args) throws IOException, InterruptedException  {
        Scanner sc = new Scanner(System.in);
        Runtime run=Runtime.getRuntime();
        System.out.println("Enter the app you wish to open? ");
        String app=sc.next();
        Thread.sleep(2000);
        Process pro=run.exec(app);
    }   
}
