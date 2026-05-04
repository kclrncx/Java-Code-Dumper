package HandsOnToms;
import java.util.Scanner;

public class LTOSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== LTO Service Menu ===");
            System.out.println("1. Register Vehicle");
            System.out.println("2. Student Permit");
            System.out.println("3. Driver's License");
            System.out.println("4. Charges");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    registerVehicle(sc);
                    break;
                case 2:
                    studentPermit(sc);
                    break;
                case 3:
                    driversLicense(sc);
                    break;
                case 4:
                    calculateCharges(sc);
                    break;
                case 5:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while(choice != 5);

        sc.close();
    }

    // 1. Vehicle Registration
    static void registerVehicle(Scanner sc) {
        System.out.println("\n--- Vehicle Registration ---");
        System.out.println("1. New");
        System.out.println("2. Renew");
        System.out.println("3. Late");
        System.out.print("Enter option: ");
        int opt = sc.nextInt();

        double fee = 0;

        switch(opt) {
            case 1: // New
                System.out.print("Enter Vehicle Model: ");
                String model = sc.next();
                System.out.print("Emission Test Passed? (true/false): ");
                boolean emission = sc.nextBoolean();
                System.out.print("Insurance Available? (true/false): ");
                boolean insurance = sc.nextBoolean();

                if(emission && insurance) {
                    fee = 2000; // example fee
                    System.out.println("Registration successful. Fee: " + fee);
                } else {
                    System.out.println("Missing requirements. Cannot register.");
                }
                break;

            case 2: // Renew
                System.out.print("Enter Plate Number: ");
                String plate = sc.next();
                System.out.print("Insurance Available? (true/false): ");
                insurance = sc.nextBoolean();

                if(insurance) {
                    fee = 1500;
                    System.out.println("Renewal successful. Fee: " + fee);
                } else {
                    System.out.println("Missing insurance. Cannot renew.");
                }
                break;

            case 3: // Late
                System.out.print("Enter Plate Number: ");
                plate = sc.next();
                System.out.print("Insurance Available? (true/false): ");
                insurance = sc.nextBoolean();
                System.out.print("Emission Test Passed? (true/false): ");
                emission = sc.nextBoolean();

                if(insurance && emission) {
                    fee = 1500 + 500; // late fee
                    System.out.println("Late renewal successful. Fee: " + fee);
                } else {
                    System.out.println("Missing requirements. Cannot process late renewal.");
                }
                break;
        }
    }

    // 2. Student Permit
    static void studentPermit(Scanner sc) {
        System.out.println("\n--- Student Permit ---");
        System.out.print("TDC Completed? (true/false): ");
        boolean tdc = sc.nextBoolean();
        System.out.print("Medical Certificate Available? (true/false): ");
        boolean medCert = sc.nextBoolean();

        if(tdc && medCert) {
            double fee = 500;
            System.out.println("Permit approved. Fee: " + fee);
        } else {
            System.out.println("Missing requirements. Cannot process permit.");
        }
    }

    // 3. Driver's License
    static void driversLicense(Scanner sc) {
        System.out.println("\n--- Driver's License ---");
        System.out.println("1. New");
        System.out.println("2. Renew");
        System.out.println("3. Late");
        System.out.print("Enter option: ");
        int opt = sc.nextInt();

        double fee = 0;

        switch(opt) {
            case 1: // New
                System.out.print("Student Permit Available? (true/false): ");
                boolean sp = sc.nextBoolean();
                System.out.print("PDC Completed? (true/false): ");
                boolean pdc = sc.nextBoolean();
                System.out.print("Medical Certificate Available? (true/false): ");
                boolean medCert = sc.nextBoolean();
                System.out.print("Exam Passed? (true/false): ");
                boolean exam = sc.nextBoolean();

                if(sp && pdc && medCert && exam) {
                    fee = 1000;
                    System.out.println("License approved. Fee: " + fee);
                } else {
                    System.out.println("Missing requirements. Cannot issue license.");
                }
                break;

            case 2: // Renew
                System.out.print("Medical Certificate Available? (true/false): ");
                medCert = sc.nextBoolean();

                if(medCert) {
                    fee = 800;
                    System.out.println("License renewed. Fee: " + fee);
                } else {
                    System.out.println("Missing medical certificate. Cannot renew.");
                }
                break;

            case 3: // Late
                System.out.print("Medical Certificate Available? (true/false): ");
                medCert = sc.nextBoolean();
                System.out.print("Exam Passed? (true/false): ");
                exam = sc.nextBoolean();

                if(medCert && exam) {
                    fee = 800 + 300; // late fee
                    System.out.println("Late renewal successful. Fee: " + fee);
                } else {
                    System.out.println("Missing requirements. Cannot process late renewal.");
                }
                break;
        }
    }

    // 4. Charges
    static void calculateCharges(Scanner sc) {
        System.out.println("\n--- Charges ---");
        System.out.print("Enter charge amount: ");
        double charge = sc.nextDouble();
        System.out.print("Enter payment amount: ");
        double payment = sc.nextDouble();

        if(payment >= charge) {
            System.out.println("Payment successful. Change: " + (payment - charge));
        } else {
            System.out.println("Insufficient payment. Balance: " + (charge - payment));
        }
    }
}
