package PractiseDays;

import java.util.Scanner;

// Celsius temperature ko Fahrenheit mein convert karo.
public class practise_day1_question8 {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the celcius temp");
        double cel=sc.nextDouble();
        double fr=(cel*1.8)+32;
        System.out.println(fr);
    }
}
