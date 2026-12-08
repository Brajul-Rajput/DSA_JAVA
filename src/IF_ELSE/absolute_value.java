package IF_ELSE;

import java.util.Scanner;

public class absolute_value {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number : ");
        int num = sc.nextInt();

        if (num < 0) {
            num = num * -1;
            System.out.println(num);
        } else {
            System.out.println(num);
        }
    }

}