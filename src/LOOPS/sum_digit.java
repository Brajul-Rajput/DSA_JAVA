package LOOPS;

import java.util.Scanner;

public class sum_digit {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value : ");
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            sum=sum+i;
        }
        System.out.println(sum);
    }
}
