package LOOPS;

import java.util.Scanner;

public class Ap_print {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the n'th terms : ");
        int n=sc.nextInt();

        for(int i=2;i<=3*n-1;i=i+3){
            System.out.print(i+" ");
        }
    }
}
