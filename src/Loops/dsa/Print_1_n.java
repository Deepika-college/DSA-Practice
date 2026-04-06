package Loops.dsa;

import java.util.Scanner;

public class Print_1_n {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the value of n : ");
        int n = scn.nextInt();
        for(int i = 1; i<=n ; i++){
            System.out.println(i);
        }
    }
}
