package HandsOnToms;

import java.util.Scanner;
public class ThreeSubjectGrades {
    
    static byte GetMath(Scanner sc){

        System.out.println("Enter Grade for Math: ");
        byte math = sc.nextByte();
        return math;
    }
    static byte GetEng(Scanner sc){

        System.out.println("Enter Grade for English: ");
        byte math = sc.nextByte();
        return math;
    }
    static byte GetFilp(Scanner sc){

        System.out.println("Enter Grade for Filipino: ");
        byte math = sc.nextByte();
        return math;
    }

    static double ComputeAvg(Scanner sc, byte Math, byte English, byte Filipino){
        return (Math + English + Filipino) / 3;
    }

    static void DispAvg(double yourAverage){
        System.out.println("Your Average is: " + yourAverage);
    }

    static void DispRemarks(double yourAverage){
        if(yourAverage >= 75){
            System.out.println("Remarks: You Passed!");
        }else{
            System.out.println("Remarks: The fck!?");
        }
    }

public static void main(String[] args){

    Scanner sc = new Scanner(System.in);

        byte math = GetMath(sc);
        byte english = GetEng(sc);
        byte filipino = GetFilp(sc);
        double yourAverage = ComputeAvg(sc, math, english, filipino);
        DispAvg(yourAverage);
        DispRemarks(yourAverage);
}
}
