package BASIC;

import java.util.Scanner;


public class input_radius {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the radius  : ");
        double radius =sc.nextDouble();
        double area =3.14*radius*radius;
        System.out.println("Area of the circle  : "+area);
    }
}
