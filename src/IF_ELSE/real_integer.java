package IF_ELSE;

import java.util.Scanner;

public class real_integer {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number : ");
        double num=sc.nextDouble();
        int num2=(int)num;
        if(num-num2>0){
            System.out.println("not integer number ");
        }
        else{
            System.out.println("integer  number ");
        }
    }
}
