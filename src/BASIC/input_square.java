package BASIC;

import java.util.Scanner;

public class input_square {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of the sqaure  : ");
        double len=sc.nextDouble();
        double area=len*len;
        System.out.println("Area of the Square  : "+area);
    }
}
