package Loops.dsa;

import java.awt.datatransfer.SystemFlavorMap;
import java.nio.channels.ScatteringByteChannel;
import java.util.Scanner;

public class Even_Number {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the value of n : ");
        int n = scn.nextInt();
        for(int i = 0 ; i<=n ; i++){
            if(i%2==0){
                System.out.println("Even Number : " +i);
            }
        }
    }
}
