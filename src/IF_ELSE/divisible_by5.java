package IF_ELSE;

import java.util.Scanner;

public class divisible_by5 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number : ");
        int num=sc.nextInt();
        if(num%5==0){
            System.out.println("number divisible by 5");
        }
        else{
            System.out.println("not divisible of 5");
        }
    }
}
