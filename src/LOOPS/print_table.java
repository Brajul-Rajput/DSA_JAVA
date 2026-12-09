package LOOPS;

import java.util.Scanner;

public class print_table {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of table : ");
        int num=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(num+" X "+i+" = "+num*i);
        }
    }
}
