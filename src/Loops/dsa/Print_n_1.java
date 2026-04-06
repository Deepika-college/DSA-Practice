package Loops.dsa;

import java.util.Scanner;

public class Print_n_1 {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the value of n : ");
        int n = scn.nextInt();
        for(int i = n ; i>=1 ; i--){
            System.out.println(i);
        }
    }
}
