package HandsOnToms;

import java.util.Scanner;
public class Fare {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        byte yourAge = GetAge(sc);
        Discount(yourAge);

    }
    static byte GetAge(Scanner sc){
        System.out.print("What's your age? ");
        byte age = sc.nextByte();

            if(age <= 59){
                System.out.print("Are you a student or no? Y/N: ");
                char choice = sc.next().toUpperCase().charAt(0);
                if(choice == 'Y'){
                    return 1;
                } else {
                    return 2;
                }
            }else if(age >= 60){
                return 3;
            }
        return 0;
    }

    static void Discount(byte yourAge){
        
        short fare = 200;
        switch(yourAge){

            case 1:
                System.out.println("Student Discount: 10%" + "\n" + "Fare: 200" + "\n" + "Discounted Fare: " + (fare * (1 - 0.10))); break;
            case 2:
                System.out.println("Regular Discount: 0%" + "\n" + "Fare: 200" + "\n" + "Discounted Fare: " + (fare * (1 - 0))); break;
            case 3:
                System.out.println("Senior Discount: 10%" + "\n" + "Fare: 200" + "\n" + "Discounted Fare: " + (fare * (1 - 0.10))); break;
            default:
                System.out.println("Thank you!");
        }
    }
}
