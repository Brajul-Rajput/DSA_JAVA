package IF_ELSE;

import java.util.Scanner;

public class even_odd {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number : ");
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("The number is even ");
        }
        else{
            System.out.println("The number is odd ");
        }
    }
}
