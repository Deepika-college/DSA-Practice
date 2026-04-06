package Loops.dsa;

import java.util.Scanner;

public class Count_digit {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter a number : ");
        int n = scn.nextInt();
        int count = 0;
        while(n!=0){
            n = n /10;
            count++;

        }
        System.out.println("Number of digits : "+count );
    }
}
