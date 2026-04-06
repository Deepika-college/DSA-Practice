package Loops.dsa;

import java.util.Scanner;

public class Fibonacci_Series {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the no.of terms n : ");
        int n = scn.nextInt();
        int a=0;
        int b = 1;
        int c = a+b;
        for(int i=1; i<=n ; i++){
            System.out.println(a + " ");
            a=b;
            b=c;
            c=a+b;



        }

    }
}
