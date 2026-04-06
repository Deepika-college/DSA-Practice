package Loops.dsa;

import java.util.Scanner;

public class Factorial_number {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter number for factorial : ");
        int n = scn.nextInt();
        int fact=1;
        for(int i=1; i<=n; i++){
            fact=fact*i;
        }
        System.out.println("factorial of a given number is : "+fact);
    }
}
