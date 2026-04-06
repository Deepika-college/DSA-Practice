package Loops.dsa;

import java.util.Scanner;

public class Reverse_Number {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = scn.nextInt();
        int reverse=0;
        while(n!=0){
            int digit = n%10;
            reverse = reverse * 10 + digit;
            n=n/10;

        }
        System.out.println(reverse);
    }
}
