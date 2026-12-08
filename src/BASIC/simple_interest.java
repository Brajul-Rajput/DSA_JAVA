package BASIC;

import java.util.Scanner;

public class simple_interest {
    static void main() {
        Scanner sc=new Scanner(System.in);
        double si,p,r,t;
        System.out.println("enter the principle value  : ");
        p=sc.nextDouble();
        System.out.println("enter the rate value  : ");
        r=sc.nextDouble();
        System.out.println("enter the time value  : ");
        t=sc.nextDouble();
        si=(p*r*t)/100;
        System.out.println("Simple interest is  "+si);
    }
}
