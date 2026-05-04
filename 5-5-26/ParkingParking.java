package HandsOnToms;

import java.util.Scanner;
public class ParkingParking {
    
    static short manyDay;
    static short manyNite;

    static String Car(){
        return "W Lykan Hypersport";
    }

    static double TotalDN(Scanner sc, double day, double night){
        
        System.out.println("How many times you stayed here in day? ");
        manyDay = sc.nextShort();

        System.out.println("How many times you stayed here in night? ");
        manyNite = sc.nextShort();

            if(manyDay >= 0 || manyNite >= 0){
                double feeDay = manyDay * day;
                double feeNite = manyNite * night;
                double totalFee = feeDay += feeNite;
            return totalFee;
            } return 0;

    }

    static void DispAll(double day, double night, double totalFee, String yourCar){
        System.out.println("Total Days: " + manyDay + "\n" + "Total Nights: " + manyNite);
        System.out.println("Type of Vehicle: " + yourCar);
        System.out.println("Price Day Rate: " + day + "\n" + "Price Night Rate: " + night);
        System.out.println("Total Fee: " + totalFee);
    }

public static void main(String[] args){

Scanner sc = new Scanner(System.in);

    double day = 15;
    double night = 30;

    double totalFee = TotalDN(sc, day, night);
    String yourCar = Car();
    DispAll(day, night, totalFee, yourCar);
}
}
