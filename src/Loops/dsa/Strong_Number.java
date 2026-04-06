package Loops.dsa;

import java.util.Scanner;

public class Strong_Number {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter a number : ");
        int n = scn.nextInt();
        int orgno = n;
        int fact;
        int strongno = 0;
        while(n!=0){
            fact=1;
            int digit = n%10;
            for(int i=1; i<=digit ; i++) {

                fact = fact * i;
            }
            strongno = strongno + fact ;
            n=n/10;
        }
        if(orgno == strongno){
            System.out.println(orgno+ " is a strong number");
        }else {
            System.out.println(orgno+" is not a strong number ");
        }

    }
}
