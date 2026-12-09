package LOOPS;

import java.util.Scanner;

public class GP_series {
    static void main() {
        // 1,2,4,8,16 -----nth
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the nth terms : ");
        int n=sc.nextInt();
        int a=1,r=2;
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            a*=r;
        }
    }
}
