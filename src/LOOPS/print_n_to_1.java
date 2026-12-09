package LOOPS;

import java.util.Scanner;

public class print_n_to_1 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number : ");
        int num=sc.nextInt();
        for(int i=num;i>=0;i--){
            System.out.print(i+" ");
        }
    }
}
