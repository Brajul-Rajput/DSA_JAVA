package BASIC;

import java.util.Scanner;

public class input_sum {
    static void main() {
        Scanner sc=new Scanner(System.in);
        int a,b,c;
        System.out.println("enter the a value  : ");
        a=sc.nextInt();
        System.out.println("enter the b value  : ");
        b=sc.nextInt();
        System.out.println("enter the c value  : ");
        c=sc.nextInt();
        int sum=a+b+c;
        System.out.println("sum of 3 number  "+ sum);
    }
}
