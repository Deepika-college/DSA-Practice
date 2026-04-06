package Loops.dsa;

import java.util.Scanner;

public class Armstrong_Number {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter a number : ");
        int n = scn.nextInt();
        int org1=n;
        int org2 = n;
        int Arms = 0;
        int c = 0;
        while(n!=0){
            int digit = n % 10;
            c++;
            n = n/10;
        }
        System.out.println("number of digit is : "+c);

        while(org1!=0){
             int d = org1 % 10;
            Arms = Arms + (int)Math.pow(d , c);
            org1 = org1/10;

        }
        if(Arms == org2){
            System.out.println(org2 + " is an Armstrong Number");
        }else {
            System.out.println(org2 + " is not an Armstrong Number ");
        }
    }
}
